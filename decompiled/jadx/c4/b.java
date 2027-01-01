package c4;

import u2.l;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f2455a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0100  */
    /* JADX WARN: Code duplicated, block: B:103:0x0104  */
    /* JADX WARN: Code duplicated, block: B:104:0x0109  */
    /* JADX WARN: Code duplicated, block: B:162:0x019b  */
    /* JADX WARN: Code duplicated, block: B:164:0x019f  */
    /* JADX WARN: Code duplicated, block: B:167:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:169:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:170:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:241:0x025b  */
    /* JADX WARN: Code duplicated, block: B:243:0x025f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0265  */
    /* JADX WARN: Code duplicated, block: B:248:0x0269  */
    /* JADX WARN: Code duplicated, block: B:249:0x026e  */
    /* JADX WARN: Code duplicated, block: B:262:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fd A[DONT_INVERT] */
    public static final int c(byte[] bArr, int i4) {
        int i5;
        boolean z4;
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        int i8;
        boolean z7;
        int i9;
        boolean z8;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            byte b5 = bArr[i10];
            if (b5 >= 0) {
                int i13 = i12 + 1;
                if (i12 == i4) {
                    return i11;
                }
                if (b5 != 10 && b5 != 13) {
                    if (b5 >= 0 && b5 < 32) {
                        z5 = true;
                    } else {
                        if (127 <= b5 && b5 < 160) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (!z5) {
                    }
                    return -1;
                }
                if (b5 == 65533) {
                    return -1;
                }
                i11 += b5 < 65536 ? 1 : 2;
                i10++;
                while (true) {
                    i12 = i13;
                    if (i10 >= length || bArr[i10] < 0) {
                        break;
                    }
                    int i14 = i10 + 1;
                    byte b6 = bArr[i10];
                    i13 = i12 + 1;
                    if (i12 == i4) {
                        return i11;
                    }
                    if (b6 != 10 && b6 != 13) {
                        if (b6 >= 0 && b6 < 32) {
                            z4 = true;
                        } else {
                            if (127 <= b6 && b6 < 160) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (!z4) {
                            if (b6 == 65533) {
                                if (b6 < 65536) {
                                    i5 = 1;
                                } else {
                                    i5 = 2;
                                }
                                i11 += i5;
                                i10 = i14;
                            }
                        }
                    } else if (b6 == 65533) {
                        if (b6 < 65536) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                        i11 += i5;
                        i10 = i14;
                    }
                    return -1;
                }
            }
            if ((b5 >> 5) == -2) {
                int i15 = i10 + 1;
                if (length <= i15) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                byte b7 = bArr[i10];
                byte b8 = bArr[i15];
                if (!((b8 & 192) == 128)) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                int i16 = (b8 ^ 3968) ^ (b7 << 6);
                if (i16 < 128) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                i6 = i12 + 1;
                if (i12 == i4) {
                    return i11;
                }
                if (i16 != 10 && i16 != 13) {
                    if (i16 >= 0 && i16 < 32) {
                        z8 = true;
                    } else {
                        if (127 <= i16 && i16 < 160) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    }
                    if (!z8) {
                        if (i16 == 65533) {
                            if (i16 < 65536) {
                                i9 = 1;
                            } else {
                                i9 = 2;
                            }
                            i11 += i9;
                            l lVar = l.f6223a;
                            i10 += 2;
                        }
                    }
                } else if (i16 == 65533) {
                    if (i16 < 65536) {
                        i9 = 1;
                    } else {
                        i9 = 2;
                    }
                    i11 += i9;
                    l lVar2 = l.f6223a;
                    i10 += 2;
                }
                return -1;
            }
            if ((b5 >> 4) == -2) {
                int i17 = i10 + 2;
                if (length <= i17) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                byte b9 = bArr[i10];
                byte b10 = bArr[i10 + 1];
                if (!((b10 & 192) == 128)) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                byte b11 = bArr[i17];
                if (!((b11 & 192) == 128)) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                int i18 = ((b11 ^ (-123008)) ^ (b10 << 6)) ^ (b9 << 12);
                if (i18 < 2048) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                if (55296 <= i18 && i18 < 57344) {
                    if (i12 == i4) {
                        return i11;
                    }
                    return -1;
                }
                i6 = i12 + 1;
                if (i12 == i4) {
                    return i11;
                }
                if (i18 != 10 && i18 != 13) {
                    if (i18 >= 0 && i18 < 32) {
                        z7 = true;
                    } else {
                        if (127 <= i18 && i18 < 160) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    if (!z7) {
                        if (i18 == 65533) {
                            if (i18 < 65536) {
                                i8 = 1;
                            } else {
                                i8 = 2;
                            }
                            i11 += i8;
                            l lVar3 = l.f6223a;
                            i10 += 3;
                        }
                    }
                } else if (i18 == 65533) {
                    if (i18 < 65536) {
                        i8 = 1;
                    } else {
                        i8 = 2;
                    }
                    i11 += i8;
                    l lVar4 = l.f6223a;
                    i10 += 3;
                }
                return -1;
            }
            if ((b5 >> 3) != -2) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            int i19 = i10 + 3;
            if (length <= i19) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            byte b12 = bArr[i10];
            byte b13 = bArr[i10 + 1];
            if (!((b13 & 192) == 128)) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            byte b14 = bArr[i10 + 2];
            if (!((b14 & 192) == 128)) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            byte b15 = bArr[i19];
            if (!((b15 & 192) == 128)) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            int i20 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b12 << 18);
            if (i20 > 1114111) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            if (55296 <= i20 && i20 < 57344) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            if (i20 < 65536) {
                if (i12 == i4) {
                    return i11;
                }
                return -1;
            }
            i6 = i12 + 1;
            if (i12 == i4) {
                return i11;
            }
            if (i20 != 10 && i20 != 13) {
                if (i20 >= 0 && i20 < 32) {
                    z6 = true;
                } else {
                    if (127 <= i20 && i20 < 160) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                if (!z6) {
                    if (i20 == 65533) {
                        if (i20 < 65536) {
                            i7 = 1;
                        } else {
                            i7 = 2;
                        }
                        i11 += i7;
                        l lVar5 = l.f6223a;
                        i10 += 4;
                    }
                }
            } else if (i20 == 65533) {
                if (i20 < 65536) {
                    i7 = 1;
                } else {
                    i7 = 2;
                }
                i11 += i7;
                l lVar6 = l.f6223a;
                i10 += 4;
            }
            return -1;
            i12 = i6;
        }
        return i11;
    }

    public static final void d(b4.g gVar, b4.d dVar, int i4, int i5) {
        e3.f.e(gVar, "<this>");
        e3.f.e(dVar, "buffer");
        dVar.d(gVar.f(), i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c5) {
        if ('0' <= c5 && c5 < ':') {
            return c5 - '0';
        }
        char c6 = 'a';
        if (!('a' <= c5 && c5 < 'g')) {
            c6 = 'A';
            if (!('A' <= c5 && c5 < 'G')) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c5);
            }
        }
        return (c5 - c6) + 10;
    }

    public static final char[] f() {
        return f2455a;
    }
}
