package com.tomdalling.toms_data_onion;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

final class Layer7Handler {

    private static final String PROGRAM_COUNTER = "pc";
    private static final String MEM_PTR = "ptr";
    private static final String MEM_CURSOR = "(ptr+c)";
    private static final Map<Integer, String> REGISTERS8 =
            Map.of(1, "a", 2, "b", 3, "c", 4, "d", 5, "e", 6, "f", 7, MEM_CURSOR);
    private static final Map<Integer, String> REGISTERS32 =
            Map.of(1, "la", 2, "lb", 3, "lc", 4, "ld", 5, MEM_PTR, 6, PROGRAM_COUNTER);

    private Layer7Handler() {}

    public static byte[] handle(final byte[] bytes) {
        final Map<Integer, Instruction> instructions = Parser.parse(bytes);
        final Map<String, Integer> registers = new HashMap<>();
        final byte[] memory = Arrays.copyOf(bytes, bytes.length);
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        State state = new State(false, registers, memory, baos);
        while (!state.halt()) {
            state = instructions.get(state.pc()).run(state);
        }
        return baos.toByteArray();
    }

    private record State(
            boolean halt,
            Map<String, Integer> registers,
            byte[] memory,
            ByteArrayOutputStream baos) {

        public int pc() {
            return this.getRegister(PROGRAM_COUNTER);
        }

        public int getRegister(final String name) {
            if (MEM_CURSOR.equals(name)) {
                return unsigned(this.memory[this.getMemoryAddress()]);
            } else {
                return this.registers.getOrDefault(name, 0);
            }
        }

        public State setRegister(final String name, final int value) {
            if (MEM_CURSOR.equals(name)) {
                this.memory[this.getMemoryAddress()] = (byte) (value & 0xFF);
            } else {
                this.registers.put(name, value);
            }
            return this;
        }

        private int getMemoryAddress() {
            return this.getRegister(MEM_PTR) + this.getRegister("c");
        }

        public State incrementPc(final int increment) {
            return this.setRegister(PROGRAM_COUNTER, this.pc() + increment);
        }

        public State withPc(final int withPc) {
            return this.setRegister(PROGRAM_COUNTER, withPc);
        }

        public State withHalt(final boolean withHalt) {
            return new State(withHalt, this.registers, this.memory, this.baos);
        }
    }

    private enum InstructionType {
        ADD(VirtualMachine::add, 1),
        APTR(VirtualMachine::aptr, 2),
        CMP(VirtualMachine::cmp, 1),
        HALT(VirtualMachine::halt, 1),
        JEZ(VirtualMachine::jez, 5),
        JNZ(VirtualMachine::jnz, 5),
        MV(VirtualMachine::mv, 1),
        MV32(VirtualMachine::mv32, 1),
        MVI(VirtualMachine::mvi, 2),
        MVI32(VirtualMachine::mvi32, 5),
        OUT(VirtualMachine::out, 1),
        SUB(VirtualMachine::sub, 1),
        XOR(VirtualMachine::xor, 1),
        NOP(VirtualMachine::defaultExecution, 1);

        InstructionType(final Execution execution, final int size) {
            this.size = size;
            this.execution = execution;
        }

        private final int size;
        private final Execution execution;

        public State run(final Instruction instruction, final State state) {
            return this.execution.run(instruction, state);
        }
    }

    record Instruction(InstructionType type, int... args) {

        public State run(final State state) {
            return this.type.run(this, state);
        }
    }

    @FunctionalInterface
    private interface Execution {
        State run(Instruction instruction, State state);
    }

    @SuppressWarnings("PMD.TooManyMethods")
    private static final class VirtualMachine {

        public static State add(final Instruction instruction, final State state) {
            final int a = state.getRegister("a");
            final int b = state.getRegister("b");
            return state.setRegister("a", (a + b) % 256).incrementPc(instruction.type().size);
        }

        public static State aptr(final Instruction instruction, final State state) {
            final int ptr = state.getRegister(MEM_PTR);
            final int imm8 = instruction.args()[0];
            return state.setRegister(MEM_PTR, ptr + imm8).incrementPc(instruction.type().size);
        }

        public static State cmp(final Instruction instruction, final State state) {
            final int a = state.getRegister("a");
            final int b = state.getRegister("b");
            return state.setRegister("f", a == b ? 0 : 1).incrementPc(instruction.type().size);
        }

        public static State jez(final Instruction instruction, final State state) {
            return doJump(state.getRegister("f") == 0, instruction, state);
        }

        public static State jnz(final Instruction instruction, final State state) {
            return doJump(state.getRegister("f") != 0, instruction, state);
        }

        public static State doJump(
                final boolean jump, final Instruction instruction, final State state) {
            final int nextPc = jump ? instruction.args()[0] : state.pc() + instruction.type().size;
            return state.withPc(nextPc);
        }

        public static State mv(final Instruction instruction, final State state) {
            final int src = state.getRegister(REGISTERS8.get(instruction.args()[1]));
            return doMv(instruction, state, src);
        }

        public static State mvi(final Instruction instruction, final State state) {
            return doMv(instruction, state, instruction.args()[1]);
        }

        private static State doMv(
                final Instruction instruction, final State state, final int value) {
            state.setRegister(REGISTERS8.get(instruction.args()[0]), value);
            return state.incrementPc(instruction.type().size);
        }

        public static State mv32(final Instruction instruction, final State state) {
            final int src = state.getRegister(REGISTERS32.get(instruction.args()[1]));
            return doMv32(instruction, state, src);
        }

        public static State mvi32(final Instruction instruction, final State state) {
            return doMv32(instruction, state, instruction.args()[1]);
        }

        private static State doMv32(
                final Instruction instruction, final State state, final int value) {
            final String register = REGISTERS32.get(instruction.args()[0]);
            state.setRegister(register, value);
            if (PROGRAM_COUNTER.equals(register)) {
                return state;
            } else {
                return state.incrementPc(instruction.type().size);
            }
        }

        public static State out(final Instruction instruction, final State state) {
            state.baos().write(state.getRegister("a") % 256);
            return state.incrementPc(instruction.type().size);
        }

        public static State sub(final Instruction instruction, final State state) {
            final int a = state.getRegister("a");
            final int b = state.getRegister("b");
            return state.setRegister("a", a - b < 0 ? a - b + 256 : a - b)
                    .incrementPc(instruction.type().size);
        }

        public static State xor(final Instruction instruction, final State state) {
            final int a = state.getRegister("a");
            final int b = state.getRegister("b");
            return state.setRegister("a", a ^ b).incrementPc(instruction.type().size);
        }

        public static State halt(final Instruction instruction, final State state) {
            return state.withHalt(true);
        }

        public static State defaultExecution(final Instruction instruction, final State state) {
            return state.incrementPc(instruction.type().size);
        }
    }

    private static final class Parser {

        @SuppressWarnings({
            "PMD.AvoidInstantiatingObjectsInLoops",
            "PMD.AvoidLiteralsInIfCondition"
        })
        public static Map<Integer, Instruction> parse(final byte[] bytes) {
            final Map<Integer, Instruction> instructions = new HashMap<>();
            int pos = 0;
            while (pos < bytes.length) {
                final byte b = bytes[pos];
                final Instruction instruction =
                        switch (b) {
                            case (byte) 0xC2 -> new Instruction(InstructionType.ADD);
                            case (byte) 0xE1 -> {
                                final int imm8 = unsigned(bytes[pos + 1]);
                                yield new Instruction(InstructionType.APTR, imm8);
                            }
                            case (byte) 0xC1 -> new Instruction(InstructionType.CMP);
                            case (byte) 0x01 -> new Instruction(InstructionType.HALT);
                            case (byte) 0x21 -> {
                                final int imm32 = imm32(bytes, pos);
                                yield new Instruction(InstructionType.JEZ, imm32);
                            }
                            case (byte) 0x22 -> {
                                final int imm32 = imm32(bytes, pos);
                                yield new Instruction(InstructionType.JNZ, imm32);
                            }
                            case (byte) 0x02 -> new Instruction(InstructionType.OUT);
                            case (byte) 0xC3 -> new Instruction(InstructionType.SUB);
                            case (byte) 0xC4 -> new Instruction(InstructionType.XOR);
                            default -> {
                                final int op = b & 0b11000000;
                                final int dest = (b & 0b00111000) >>> 3;
                                final int src = b & 0b00000111;
                                if (op == 0b01000000) {
                                    if (src == 0) {
                                        final int imm8 = unsigned(bytes[pos + 1]);
                                        yield new Instruction(InstructionType.MVI, dest, imm8);
                                    } else {
                                        yield new Instruction(InstructionType.MV, dest, src);
                                    }
                                } else if (op == 0b10000000) {
                                    if (src == 0) {
                                        final int imm32 = imm32(bytes, pos);
                                        yield new Instruction(InstructionType.MVI32, dest, imm32);
                                    } else {
                                        yield new Instruction(InstructionType.MV32, dest, src);
                                    }
                                } else {
                                    yield new Instruction(InstructionType.NOP);
                                }
                            }
                        };
                if (instruction.type() != InstructionType.NOP) {
                    instructions.put(pos, instruction);
                }
                pos += instruction.type().size;
            }
            return instructions;
        }

        private static int imm32(final byte[] bytes, final int pos) {
            return unsigned(bytes[pos + 4]) << 24
                    | unsigned(bytes[pos + 3]) << 16
                    | unsigned(bytes[pos + 2]) << 8
                    | unsigned(bytes[pos + 1]);
        }
    }

    private static int unsigned(final byte b) {
        return Byte.toUnsignedInt(b);
    }
}
