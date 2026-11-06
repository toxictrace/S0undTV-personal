package p388p6;

import p204W5.C2698b;

enum EnumC6914c {
    DATA_MASK_000 {
        @Override
        boolean mo32819f(int i, int j) {
            return ((i + j) & 1) == 0;
        }
    },
    DATA_MASK_001 {
        @Override
        boolean mo32819f(int i, int j) {
            return (i & 1) == 0;
        }
    },
    DATA_MASK_010 {
        @Override
        boolean mo32819f(int i, int j) {
            return j % 3 == 0;
        }
    },
    DATA_MASK_011 {
        @Override
        boolean mo32819f(int i, int j) {
            return (i + j) % 3 == 0;
        }
    },
    DATA_MASK_100 {
        @Override
        boolean mo32819f(int i, int j) {
            return (((i / 2) + (j / 3)) & 1) == 0;
        }
    },
    DATA_MASK_101 {
        @Override
        boolean mo32819f(int i, int j) {
            return (i * j) % 6 == 0;
        }
    },
    DATA_MASK_110 {
        @Override
        boolean mo32819f(int i, int j) {
            return (i * j) % 6 < 3;
        }
    },
    DATA_MASK_111 {
        @Override
        boolean mo32819f(int i, int j) {
            return ((i + j + ((i * j) % 3)) & 1) == 0;
        }
    };

    static final EnumC6914c f29906n = DATA_MASK_000;
    static final EnumC6914c f29907o = DATA_MASK_001;
    static final EnumC6914c f29908p = DATA_MASK_010;
    static final EnumC6914c f29909q = DATA_MASK_011;
    static final EnumC6914c f29910r = DATA_MASK_100;
    static final EnumC6914c f29911s = DATA_MASK_101;
    static final EnumC6914c f29912t = DATA_MASK_110;
    static final EnumC6914c f29913u = DATA_MASK_111;

    abstract boolean mo32819f(int i, int j);

    final void m32820i(C2698b matrix, int size) {
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (mo32819f(y, x)) {
                    matrix.m12699e(x, y);
                }
            }
        }
    }
}
