package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import java.util.ArrayList;

/* JADX INFO: renamed from: hB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4636hB1 implements InterfaceC1108Kq1 {
    public static final short[] T = new short[0];
    public Object O;
    public long P;
    public long Q;
    public int R;
    public final Object S;

    public C4636hB1(C0467Em0 c0467Em0, int i, C9307ye c9307ye, long j, long j2) {
        this.S = c0467Em0;
        this.R = i;
        this.O = c9307ye;
        this.P = j;
        this.Q = j2;
    }

    public static int a(C5510kT1 c5510kT1, long j, int i, long j2) {
        if (j <= 0) {
            return 0;
        }
        if (!c5510kT1.d) {
            return (int) Math.min(j / j2, i);
        }
        long j3 = c5510kT1.c;
        return j >= j3 ? i : (int) ((((long) i) * j) / j3);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0032 A[RETURN] */
    public static C2824aR g(EY2 ey2, a aVar, int i) {
        Ha3 ha3 = aVar.u;
        C2824aR c2824aR = ha3 == null ? null : ha3.R;
        if (c2824aR != null && c2824aR.P) {
            int[] iArr = c2824aR.R;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = c2824aR.T;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                }
                if (ey2.l < c2824aR.S) {
                    return c2824aR;
                }
                return null;
            }
            while (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    if (ey2.l < c2824aR.S) {
                        return c2824aR;
                    }
                    return null;
                }
                i2++;
            }
        }
        return null;
    }

    public synchronized void b(long j) {
        this.P = j * 1000;
        this.O = null;
        ((ArrayList) this.S).clear();
    }

    public long c() {
        long j;
        synchronized (this.O) {
            j = (this.P * 1000) / ((long) 16000);
        }
        return j;
    }

    public synchronized void d(F6 f6) {
        if (f6 != this.O) {
            return;
        }
        C5510kT1 c5510kT1 = (C5510kT1) AbstractC6552oM.S((ArrayList) this.S);
        if (c5510kT1 == null) {
            return;
        }
        if (c5510kT1.d) {
            return;
        }
        c5510kT1.d = true;
        if (c5510kT1.c > 0 && c5510kT1.a.length() > 0) {
            this.Q += c5510kT1.c;
            this.R += c5510kT1.a.length();
        }
    }

    public short[] e(long j, long j2) {
        synchronized (this.O) {
            long j3 = 16000;
            long j4 = AbstractC9316yf3.j((j * j3) / 1000, Math.max(this.Q, this.P - ((long) this.R)), this.P);
            int iJ = (int) (AbstractC9316yf3.j((j3 * j2) / 1000, j4, this.P) - j4);
            if (iJ <= 0) {
                return T;
            }
            short[] sArr = new short[iJ];
            int i = this.R;
            int i2 = (int) (j4 % ((long) i));
            int iMin = Math.min(iJ, i - i2);
            System.arraycopy((short[]) this.S, i2, sArr, 0, iMin);
            if (iJ > iMin) {
                System.arraycopy((short[]) this.S, 0, sArr, iMin, iJ - iMin);
            }
            return sArr;
        }
    }

    public void f(int i, byte[] bArr) {
        int i2 = i / 2;
        if (i2 <= 0) {
            return;
        }
        short[] sArr = new short[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 2;
            sArr[i3] = (short) ((bArr[i4 + 1] << 8) | (bArr[i4] & 255));
        }
        if (i2 <= 0) {
            return;
        }
        synchronized (this.O) {
            try {
                int i5 = this.R;
                int i6 = i2 > i5 ? i2 - i5 : 0;
                int i7 = i2 - i6;
                int i8 = (int) ((this.P + ((long) i6)) % ((long) i5));
                int iMin = Math.min(i7, i5 - i8);
                System.arraycopy(sArr, i6, (short[]) this.S, i8, iMin);
                if (i7 > iMin) {
                    System.arraycopy(sArr, i6 + iMin, (short[]) this.S, 0, i7 - iMin);
                }
                this.P += (long) i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j;
        int iElapsedRealtime;
        if (((C0467Em0) this.S).a()) {
            MW1 mw1 = (MW1) LW1.B().P;
            if (mw1 == null || mw1.P) {
                EY2 ey2 = (EY2) ((C0467Em0) this.S).j.get((C9307ye) this.O);
                if (ey2 != null) {
                    InterfaceC2509Yd interfaceC2509Yd = ey2.b;
                    if (interfaceC2509Yd instanceof a) {
                        a aVar = (a) interfaceC2509Yd;
                        long j2 = 0;
                        boolean z = this.P > 0;
                        int i7 = aVar.p;
                        if (mw1 != null) {
                            z &= mw1.Q;
                            int i8 = mw1.R;
                            int i9 = mw1.S;
                            i = mw1.O;
                            if (aVar.u != null && !aVar.f()) {
                                C2824aR c2824aRG = g(ey2, aVar, this.R);
                                if (c2824aRG == null) {
                                    return;
                                }
                                boolean z2 = c2824aRG.Q && this.P > 0;
                                i9 = c2824aRG.S;
                                z = z2;
                            }
                            i3 = i8;
                            i2 = i9;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        C0467Em0 c0467Em0 = (C0467Em0) this.S;
                        if (c8795wi3.i()) {
                            i5 = 0;
                            i6 = 0;
                        } else {
                            if (c8795wi3.d) {
                                i5 = 100;
                            } else {
                                Exception excF = c8795wi3.f();
                                if (excF instanceof C8771we) {
                                    Status status = ((C8771we) excF).O;
                                    i4 = status.O;
                                    VQ vq = status.R;
                                    if (vq != null) {
                                        i6 = vq.P;
                                        i5 = i4;
                                    }
                                } else {
                                    i4 = 101;
                                }
                                i5 = i4;
                            }
                            i6 = -1;
                        }
                        if (z) {
                            long j3 = this.P;
                            long j4 = this.Q;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j = j3;
                            j2 = jCurrentTimeMillis;
                        } else {
                            j = 0;
                            iElapsedRealtime = -1;
                        }
                        c0467Em0.getClass();
                        LY2 ly2 = new LY2(new C3962eg1(this.R, i5, i6, j, j2, null, null, i7, iElapsedRealtime), i, i3, i2);
                        HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
                        handlerC5267jZ2.sendMessage(handlerC5267jZ2.obtainMessage(18, ly2));
                    }
                }
            }
        }
    }

    public C4636hB1(int i) {
        this.R = i;
        this.S = new short[i];
        this.O = new Object();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4636hB1(int i, boolean z) {
        this(240000);
        switch (i) {
            case 1:
                this.S = new ArrayList();
                break;
            default:
                break;
        }
    }
}
