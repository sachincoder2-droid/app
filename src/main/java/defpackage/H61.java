package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class H61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public C3937eb1 T;
    public int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ MayaForegroundService W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H61(long j, MayaForegroundService mayaForegroundService, long j2, long j3, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = j;
        this.W = mayaForegroundService;
        this.X = j2;
        this.Y = j3;
        this.Z = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((H61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new H61(this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[PHI: r1
  0x0097: PHI (r1v2 eb1) = (r1v1 eb1), (r1v4 eb1) binds: [B:37:0x007d, B:45:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0066 -> B:30:0x0069). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long j;
        C3937eb1 c3937eb1;
        MayaForegroundService mayaForegroundService;
        C3937eb1 c3937eb2;
        C3937eb1 c3937eb3;
        C3937eb1 c3937eb4;
        XO0 xo0;
        String strName;
        XU xu = XU.O;
        int i = this.U;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i == 2) {
                    j = this.S;
                    Gg3.i(obj);
                    j += 250;
                    c3937eb1 = this.W.P;
                    if (c3937eb1 == null && c3937eb1.g0.i0() && j < this.X) {
                        this.S = j;
                        this.U = 2;
                        if (R03.b(250L, this) == xu) {
                            return xu;
                        }
                        j += 250;
                        c3937eb1 = this.W.P;
                        if (c3937eb1 == null) {
                        }
                        if (!this.W.o2) {
                            mayaForegroundService = this.W;
                            c3937eb2 = mayaForegroundService.P;
                            if (c3937eb2 != null) {
                                long j2 = this.Y;
                                this.T = c3937eb2;
                                this.U = 3;
                                obj = MayaForegroundService.m1(mayaForegroundService, c3937eb2, j2, this);
                                if (obj == xu) {
                                    return xu;
                                }
                                c3937eb3 = c3937eb2;
                            } else if (!this.W.o2) {
                                if (c3937eb2 != null) {
                                    File file = AbstractC3806e6.a;
                                    xo0 = this.W.j3;
                                    if (xo0 != null) {
                                        strName = "-";
                                    } else {
                                        strName = "-";
                                    }
                                    AbstractC3806e6.c("LIVE rotate tool-owed profile=" + strName + " goaway=" + (this.Z ? 1 : 0));
                                }
                                this.W.H1();
                                this.W.U3("goaway");
                                c3937eb4 = this.W.P;
                                if (c3937eb4 != null) {
                                    c3937eb4.F0(true);
                                }
                                MayaForegroundService mayaForegroundService2 = this.W;
                                mayaForegroundService2.P = null;
                                MayaForegroundService.G3(mayaForegroundService2, true, false, 2);
                            }
                        }
                    } else if (!this.W.o2 && !this.W.e0) {
                        mayaForegroundService = this.W;
                        c3937eb2 = mayaForegroundService.P;
                        if (c3937eb2 != null) {
                            long j3 = this.Y;
                            this.T = c3937eb2;
                            this.U = 3;
                            obj = MayaForegroundService.m1(mayaForegroundService, c3937eb2, j3, this);
                            if (obj == xu) {
                                return xu;
                            }
                            c3937eb3 = c3937eb2;
                        } else if (!this.W.o2 && !this.W.e0 && this.W.P == c3937eb2) {
                            if (c3937eb2 != null && c3937eb2.y0()) {
                                File file2 = AbstractC3806e6.a;
                                xo0 = this.W.j3;
                                if (xo0 != null || (strName = xo0.name()) == null) {
                                    strName = "-";
                                }
                                AbstractC3806e6.c("LIVE rotate tool-owed profile=" + strName + " goaway=" + (this.Z ? 1 : 0));
                            }
                            this.W.H1();
                            this.W.U3("goaway");
                            c3937eb4 = this.W.P;
                            if (c3937eb4 != null) {
                                c3937eb4.F0(true);
                            }
                            MayaForegroundService mayaForegroundService3 = this.W;
                            mayaForegroundService3.P = null;
                            MayaForegroundService.G3(mayaForegroundService3, true, false, 2);
                        }
                    }
                    return ug2;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3937eb3 = this.T;
                Gg3.i(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                return ug2;
            }
            c3937eb2 = c3937eb3;
            if (!this.W.o2) {
                if (c3937eb2 != null) {
                    File file3 = AbstractC3806e6.a;
                    xo0 = this.W.j3;
                    if (xo0 != null) {
                        strName = "-";
                    } else {
                        strName = "-";
                    }
                    AbstractC3806e6.c("LIVE rotate tool-owed profile=" + strName + " goaway=" + (this.Z ? 1 : 0));
                }
                this.W.H1();
                this.W.U3("goaway");
                c3937eb4 = this.W.P;
                if (c3937eb4 != null) {
                    c3937eb4.F0(true);
                }
                MayaForegroundService mayaForegroundService4 = this.W;
                mayaForegroundService4.P = null;
                MayaForegroundService.G3(mayaForegroundService4, true, false, 2);
            }
            return ug2;
        }
        Gg3.i(obj);
        long j4 = this.V;
        this.U = 1;
        if (R03.b(j4, this) == xu) {
            return xu;
        }
        if (!this.W.o2 && !this.W.e0) {
            j = 0;
            c3937eb1 = this.W.P;
            if (c3937eb1 == null) {
            }
            if (!this.W.o2) {
                mayaForegroundService = this.W;
                c3937eb2 = mayaForegroundService.P;
                if (c3937eb2 != null) {
                    long j5 = this.Y;
                    this.T = c3937eb2;
                    this.U = 3;
                    obj = MayaForegroundService.m1(mayaForegroundService, c3937eb2, j5, this);
                    if (obj == xu) {
                        return xu;
                    }
                    c3937eb3 = c3937eb2;
                    if (((Boolean) obj).booleanValue()) {
                        return ug2;
                    }
                    c3937eb2 = c3937eb3;
                    if (!this.W.o2) {
                        if (c3937eb2 != null) {
                            File file4 = AbstractC3806e6.a;
                            xo0 = this.W.j3;
                            if (xo0 != null) {
                                strName = "-";
                            } else {
                                strName = "-";
                            }
                            AbstractC3806e6.c("LIVE rotate tool-owed profile=" + strName + " goaway=" + (this.Z ? 1 : 0));
                        }
                        this.W.H1();
                        this.W.U3("goaway");
                        c3937eb4 = this.W.P;
                        if (c3937eb4 != null) {
                            c3937eb4.F0(true);
                        }
                        MayaForegroundService mayaForegroundService5 = this.W;
                        mayaForegroundService5.P = null;
                        MayaForegroundService.G3(mayaForegroundService5, true, false, 2);
                    }
                } else if (!this.W.o2) {
                    if (c3937eb2 != null) {
                        File file5 = AbstractC3806e6.a;
                        xo0 = this.W.j3;
                        if (xo0 != null) {
                            strName = "-";
                        } else {
                            strName = "-";
                        }
                        AbstractC3806e6.c("LIVE rotate tool-owed profile=" + strName + " goaway=" + (this.Z ? 1 : 0));
                    }
                    this.W.H1();
                    this.W.U3("goaway");
                    c3937eb4 = this.W.P;
                    if (c3937eb4 != null) {
                        c3937eb4.F0(true);
                    }
                    MayaForegroundService mayaForegroundService6 = this.W;
                    mayaForegroundService6.P = null;
                    MayaForegroundService.G3(mayaForegroundService6, true, false, 2);
                }
            }
        }
        return ug2;
    }
}
