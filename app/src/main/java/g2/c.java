package g2;

enum c {
    DATA_MASK_000 {
        @Override
        boolean a(int i4, int i5) {
            return ((i4 + i5) & 1) == 0;
        }
    },
    DATA_MASK_001 {
        @Override
        boolean a(int i4, int i5) {
            return (i4 & 1) == 0;
        }
    },
    DATA_MASK_010 {
        @Override
        boolean a(int i4, int i5) {
            return i5 % 3 == 0;
        }
    },
    DATA_MASK_011 {
        @Override
        boolean a(int i4, int i5) {
            return (i4 + i5) % 3 == 0;
        }
    },
    DATA_MASK_100 {
        @Override
        boolean a(int i4, int i5) {
            return (((i4 / 2) + (i5 / 3)) & 1) == 0;
        }
    },
    DATA_MASK_101 {
        @Override
        boolean a(int i4, int i5) {
            return (i4 * i5) % 6 == 0;
        }
    },
    DATA_MASK_110 {
        @Override
        boolean a(int i4, int i5) {
            return (i4 * i5) % 6 < 3;
        }
    },
    DATA_MASK_111 {
        @Override
        boolean a(int i4, int i5) {
            return (((i4 + i5) + ((i4 * i5) % 3)) & 1) == 0;
        }
    };

    abstract boolean a(int i4, int i5);

    final void b(n1.b bVar, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            for (int i6 = 0; i6 < i4; i6++) {
                if (a(i5, i6)) {
                    bVar.d(i6, i5);
                }
            }
        }
    }
}
