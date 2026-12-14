package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.InputStream;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: r83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7301r83 {
    public static C6986pz0 a;

    public static InterfaceC9308ye0 a(InterfaceC9308ye0 interfaceC9308ye0, int i) {
        int i2;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i).toString());
        }
        if (i == -1) {
            i2 = 2;
            i = 0;
        } else {
            i2 = 1;
        }
        boolean z = interfaceC9308ye0 instanceof InterfaceC1802Ri0;
        O50 o50 = O50.O;
        return z ? ((InterfaceC1802Ri0) interfaceC9308ye0).a(o50, i, i2) : new DD(i, i2, o50, interfaceC9308ye0);
    }

    public static final Object b(InterfaceC9308ye0 interfaceC9308ye0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        int i = AbstractC1786Re0.a;
        Object objB = a(new ID(new C1682Qe0(interfaceC0555Fi0, null, 0), interfaceC9308ye0, O50.O, -2, 1), 0).b(C1615Pn1.O, interfaceC4174fU);
        XU xu = XU.O;
        UG2 ug2 = UG2.a;
        if (objB != xu) {
            objB = ug2;
        }
        return objB == xu ? objB : ug2;
    }

    public static final InterfaceC9308ye0 c(InterfaceC9308ye0 interfaceC9308ye0) {
        if (interfaceC9308ye0 instanceof InterfaceC2336Wl2) {
            return interfaceC9308ye0;
        }
        Z80 z80 = Z80.k0;
        MP mp = MP.q0;
        if (interfaceC9308ye0 instanceof C9134y00) {
            C9134y00 c9134y00 = (C9134y00) interfaceC9308ye0;
            if (c9134y00.P == z80 && c9134y00.Q == mp) {
                return interfaceC9308ye0;
            }
        }
        return new C9134y00(interfaceC9308ye0);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(InterfaceC9308ye0 interfaceC9308ye0, InterfaceC4174fU interfaceC4174fU) {
        C1994Te0 c1994Te0;
        C5766lQ1 c5766lQ1;
        C6989q e;
        C8488vb c8488vb;
        if (interfaceC4174fU instanceof C1994Te0) {
            c1994Te0 = (C1994Te0) interfaceC4174fU;
            int i = c1994Te0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1994Te0.U = i - Integer.MIN_VALUE;
            } else {
                c1994Te0 = new C1994Te0(interfaceC4174fU);
            }
        } else {
            c1994Te0 = new C1994Te0(interfaceC4174fU);
        }
        Object obj = c1994Te0.T;
        Object obj2 = XU.O;
        int i2 = c1994Te0.U;
        Object obj3 = B53.a;
        if (i2 == 0) {
            Gg3.i(obj);
            C5766lQ1 c5766lQ2 = new C5766lQ1();
            c5766lQ2.O = obj3;
            C8488vb c8488vb2 = new C8488vb(c5766lQ2, 3);
            try {
                c1994Te0.R = c5766lQ2;
                c1994Te0.S = c8488vb2;
                c1994Te0.U = 1;
                if (interfaceC9308ye0.b(c8488vb2, c1994Te0) != obj2) {
                    c5766lQ1 = c5766lQ2;
                    obj2 = c5766lQ1.O;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element");
                    }
                }
            } catch (C6989q e2) {
                c5766lQ1 = c5766lQ2;
                e = e2;
                c8488vb = c8488vb2;
                if (e.O != c8488vb) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8488vb = c1994Te0.S;
            c5766lQ1 = c1994Te0.R;
            try {
                Gg3.i(obj);
            } catch (C6989q e3) {
                e = e3;
                if (e.O != c8488vb) {
                    throw e;
                }
            }
            obj2 = c5766lQ1.O;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0069, please report this as an issue */
    public static final Object e(InterfaceC9308ye0 interfaceC9308ye0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C2098Ue0 c2098Ue0;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        C5766lQ1 c5766lQ1;
        C6989q e;
        C1578Pe0 c1578Pe0;
        if (interfaceC4174fU instanceof C2098Ue0) {
            c2098Ue0 = (C2098Ue0) interfaceC4174fU;
            int i = c2098Ue0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2098Ue0.V = i - Integer.MIN_VALUE;
            } else {
                c2098Ue0 = new C2098Ue0(interfaceC4174fU);
            }
        } else {
            c2098Ue0 = new C2098Ue0(interfaceC4174fU);
        }
        Object obj = c2098Ue0.U;
        Object obj2 = XU.O;
        int i2 = c2098Ue0.V;
        Object obj3 = B53.a;
        if (i2 == 0) {
            Gg3.i(obj);
            C5766lQ1 c5766lQ2 = new C5766lQ1();
            c5766lQ2.O = obj3;
            C1578Pe0 c1578Pe1 = new C1578Pe0(1, interfaceC0555Fi0, c5766lQ2);
            try {
                c2098Ue0.R = interfaceC0555Fi0;
                c2098Ue0.S = c5766lQ2;
                c2098Ue0.T = c1578Pe1;
                c2098Ue0.V = 1;
                if (interfaceC9308ye0.b(c1578Pe1, c2098Ue0) != obj2) {
                    interfaceC0555Fi1 = interfaceC0555Fi0;
                    c5766lQ1 = c5766lQ2;
                    obj2 = c5766lQ1.O;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC0555Fi1);
                    }
                }
            } catch (C6989q e2) {
                interfaceC0555Fi1 = interfaceC0555Fi0;
                c5766lQ1 = c5766lQ2;
                e = e2;
                c1578Pe0 = c1578Pe1;
                if (e.O != c1578Pe0) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1578Pe0 = c2098Ue0.T;
            c5766lQ1 = c2098Ue0.S;
            interfaceC0555Fi1 = c2098Ue0.R;
            try {
                Gg3.i(obj);
            } catch (C6989q e3) {
                e = e3;
                if (e.O != c1578Pe0) {
                    throw e;
                }
            }
            obj2 = c5766lQ1.O;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC0555Fi1);
            }
        }
        return obj2;
    }

    public static long g(ContentResolver contentResolver, Uri uri) {
        Object nu1;
        long j;
        try {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                try {
                    if (assetFileDescriptorOpenAssetFileDescriptor.getLength() != -1) {
                        long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                        AbstractC8254uh3.a(assetFileDescriptorOpenAssetFileDescriptor, null);
                        return length;
                    }
                    AbstractC8254uh3.a(assetFileDescriptorOpenAssetFileDescriptor, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(assetFileDescriptorOpenAssetFileDescriptor, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    byte[] bArr = new byte[65536];
                    j = 0;
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i < 0) {
                            break;
                        }
                        j += (long) i;
                    }
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            } else {
                j = -1;
            }
            nu1 = Long.valueOf(j);
        } catch (Throwable th5) {
            nu1 = new NU1(th5);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1L;
        }
        return ((Number) nu1).longValue();
    }

    public static final ZN1 h(InterfaceC9308ye0 interfaceC9308ye0, C3639dU c3639dU, InterfaceC5005ia2 interfaceC5005ia2, Object obj) {
        C5294jf0 c5294jf0C = AbstractC8909x83.c(interfaceC9308ye0, 1);
        C2544Yl2 c2544Yl2A = U63.a(obj);
        int i = interfaceC5005ia2.equals(C4737ha2.a) ? 1 : 4;
        C2410Xe0 c2410Xe0 = new C2410Xe0(interfaceC5005ia2, (InterfaceC9308ye0) c5294jf0C.d, c2544Yl2A, obj, null);
        PU puL = ZF2.l(c3639dU, (PU) c5294jf0C.e);
        M fk0 = i == 2 ? new FK0(puL, c2410Xe0) : new C2020Tk2(puL, true);
        fk0.x0(i, fk0, c2410Xe0);
        return new ZN1(c2544Yl2A);
    }

    public abstract void f(Object obj);

    public abstract void i();
}
