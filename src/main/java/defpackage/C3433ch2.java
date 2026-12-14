package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: ch2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3433ch2 {
    public final InterfaceC0139Bi0 a;
    public Object b;
    public C2431Xj1 c;
    public int j;
    public int d = -1;
    public final RF0 e = new RF0(10);
    public final C4249fk1 f = new C4249fk1();
    public final C5319jk1 g = new C5319jk1();
    public final C8266uk1 h = new C8266uk1(new RY[16]);
    public final C7371rQ i = new C7371rQ(this, 1);
    public final RF0 k = new RF0(10);
    public final HashMap l = new HashMap();

    public C3433ch2(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = interfaceC0139Bi0;
    }

    public final void a(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        long[] jArr;
        int i;
        Object obj2 = this.b;
        C2431Xj1 c2431Xj1 = this.c;
        int i2 = this.d;
        this.b = obj;
        this.c = (C2431Xj1) this.f.e(obj);
        if (this.d == -1) {
            this.d = AbstractC0757Hg2.k().d();
        }
        C7371rQ c7371rQ = this.i;
        C8266uk1 c8266uk1C = T03.c();
        try {
            c8266uk1C.c(c7371rQ);
            E03.d(interfaceC0139Bi0, interfaceC0035Ai0);
            c8266uk1C.o(c8266uk1C.Q - 1);
            Object obj3 = this.b;
            int i3 = this.d;
            C2431Xj1 c2431Xj2 = this.c;
            if (c2431Xj2 != null) {
                long[] jArr2 = c2431Xj2.a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr2[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    int i8 = (i4 << 3) + i7;
                                    Object obj4 = c2431Xj2.b[i8];
                                    boolean z = c2431Xj2.c[i8] != i3;
                                    if (z) {
                                        d(obj3, obj4);
                                    }
                                    if (z) {
                                        c2431Xj2.e(i8);
                                    }
                                    i = 8;
                                } else {
                                    i = i5;
                                }
                                j >>= i;
                                i7++;
                                i5 = i;
                                jArr2 = jArr2;
                            }
                            jArr = jArr2;
                            if (i6 != i5) {
                                break;
                            }
                        } else {
                            jArr = jArr2;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                        jArr2 = jArr;
                    }
                }
            }
            this.b = obj2;
            this.c = c2431Xj1;
            this.d = i2;
        } catch (Throwable th) {
            c8266uk1C.o(c8266uk1C.Q - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18011. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean b(java.util.Set r44) {
        /*
            Method dump skipped, instruction units count: 1801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3433ch2.b(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[LOOP:0: B:15:0x0047->B:28:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:29:0x008f BREAK  A[LOOP:0: B:15:0x0047->B:28:0x008c], SYNTHETIC] */
    public final void c(Object obj, int i, Object obj2, C2431Xj1 c2431Xj1) {
        int i2;
        if (this.j > 0) {
            return;
        }
        int iB = c2431Xj1.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i2 = -1;
        } else {
            i2 = c2431Xj1.c[iB];
        }
        c2431Xj1.b[iB] = obj;
        c2431Xj1.c[iB] = i;
        if ((obj instanceof RY) && i2 != i) {
            PY pyI = ((RY) obj).i();
            this.l.put(obj, pyI.f);
            C2431Xj1 c2431Xj2 = pyI.e;
            RF0 rf0 = this.k;
            rf0.G(obj);
            Object[] objArr = c2431Xj2.b;
            long[] jArr = c2431Xj2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j & 255) < 128) {
                                InterfaceC4258fm2 interfaceC4258fm2 = (InterfaceC4258fm2) objArr[(i3 << 3) + i5];
                                if (interfaceC4258fm2 instanceof AbstractC4526gm2) {
                                    ((AbstractC4526gm2) interfaceC4258fm2).g(2);
                                }
                                rf0.y(interfaceC4258fm2, obj);
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof AbstractC4526gm2) {
                ((AbstractC4526gm2) obj).g(2);
            }
            this.e.y(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        RF0 rf0 = this.e;
        rf0.F(obj2, obj);
        if (!(obj2 instanceof RY) || ((C4249fk1) rf0.P).b(obj2)) {
            return;
        }
        this.k.G(obj2);
        this.l.remove(obj2);
    }

    public final void e() {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        char c;
        long j;
        int i4;
        int i5;
        C4249fk1 c4249fk1 = this.f;
        long[] jArr3 = c4249fk1.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j2 = jArr3[i6];
            char c2 = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((j2 & 255) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = c4249fk1.b[i10];
                        C2431Xj1 c2431Xj1 = (C2431Xj1) c4249fk1.c[i10];
                        Boolean boolValueOf = Boolean.valueOf(!((InterfaceC2483Xw1) obj).D());
                        if (boolValueOf.booleanValue()) {
                            Object[] objArr = c2431Xj1.b;
                            int[] iArr = c2431Xj1.c;
                            long[] jArr4 = c2431Xj1.a;
                            int length2 = jArr4.length - 2;
                            jArr2 = jArr3;
                            i2 = length;
                            if (length2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j4 = jArr4[i11];
                                    long[] jArr5 = jArr4;
                                    i4 = i9;
                                    c = 7;
                                    j = -9187201950435737472L;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j4 & 255) < 128) {
                                                int i14 = (i11 << 3) + i13;
                                                Object obj2 = objArr[i14];
                                                int i15 = iArr[i14];
                                                d(obj, obj2);
                                            }
                                            j4 >>= 8;
                                            i13++;
                                            i6 = i6;
                                        }
                                        i3 = i6;
                                        if (i12 != 8) {
                                            break;
                                        }
                                    } else {
                                        i3 = i6;
                                    }
                                    if (i11 == length2) {
                                        break;
                                    }
                                    i11++;
                                    i9 = i4;
                                    jArr4 = jArr5;
                                    i6 = i3;
                                }
                            } else {
                                i3 = i6;
                                c = c2;
                                i4 = i9;
                                j = -9187201950435737472L;
                            }
                        } else {
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i6;
                            c = c2;
                            j = j3;
                            i4 = i9;
                        }
                        if (boolValueOf.booleanValue()) {
                            c4249fk1.h(i10);
                        }
                        i5 = 8;
                    } else {
                        jArr2 = jArr3;
                        i2 = length;
                        i3 = i6;
                        c = c2;
                        j = j3;
                        i4 = i9;
                        i5 = i7;
                    }
                    j2 >>= i5;
                    i9 = i4 + 1;
                    i7 = i5;
                    j3 = j;
                    c2 = c;
                    jArr3 = jArr2;
                    length = i2;
                    i6 = i3;
                }
                jArr = jArr3;
                int i16 = length;
                int i17 = i6;
                if (i8 != i7) {
                    return;
                }
                length = i16;
                i = i17;
            } else {
                jArr = jArr3;
                i = i6;
            }
            if (i == length) {
                return;
            }
            i6 = i + 1;
            jArr3 = jArr;
        }
    }
}
