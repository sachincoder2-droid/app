package defpackage;

import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: zE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9467zE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public EnumC8377v92 S;
    public int T;
    public final /* synthetic */ C3710dj1 U;
    public final /* synthetic */ View V;
    public final /* synthetic */ C2505Yc W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C8322uy1 Y;
    public final /* synthetic */ InterfaceC2232Vl2 Z;
    public final /* synthetic */ C8322uy1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9467zE(C3710dj1 c3710dj1, View view, C2505Yc c2505Yc, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3710dj1;
        this.V = view;
        this.W = c2505Yc;
        this.X = interfaceC6123mk1;
        this.Y = c8322uy1;
        this.Z = interfaceC6123mk2;
        this.a0 = c8322uy2;
        this.b0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9467zE) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9467zE(this.U, this.V, this.W, this.X, this.Y, (InterfaceC6123mk1) this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        EnumC8377v92 enumC8377v92;
        int i;
        EnumC8377v92 enumC8377v93;
        Float f;
        RF2 rf2H;
        EnumC8377v92 enumC8377v94;
        C2505Yc c2505Yc;
        Float f2;
        RF2 rf2H2;
        XU xu = XU.O;
        int i2 = this.T;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.b0;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj);
                f = new Float(1.0f);
                rf2H = Ea3.h(200, 0, null, 6);
                this.T = 2;
                if (C2505Yc.c(this.W, f, rf2H, null, this, 12) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        enumC8377v94 = this.S;
                        try {
                            Gg3.i(obj);
                            C7190qj0.b(C7190qj0.a, enumC8377v94, 0.0f, 6);
                            int i3 = GE.c;
                            interfaceC6123mk1.setValue(null);
                            return ug2;
                        } catch (Throwable th) {
                            th = th;
                            C7190qj0.b(C7190qj0.a, enumC8377v94, 0.0f, 6);
                            throw th;
                        }
                    }
                    EnumC8377v92 enumC8377v95 = this.S;
                    Gg3.i(obj);
                    enumC8377v93 = enumC8377v95;
                    try {
                        c2505Yc = this.W;
                        f2 = new Float(1.0f);
                        rf2H2 = Ea3.h(300, 0, AbstractC6207n40.a, 2);
                        this.S = enumC8377v93;
                        this.T = 4;
                        if (C2505Yc.c(c2505Yc, f2, rf2H2, null, this, 12) == xu) {
                            return xu;
                        }
                        enumC8377v94 = enumC8377v93;
                        C7190qj0.b(C7190qj0.a, enumC8377v94, 0.0f, 6);
                        int i4 = GE.c;
                        interfaceC6123mk1.setValue(null);
                        return ug2;
                    } catch (Throwable th2) {
                        th = th2;
                        enumC8377v94 = enumC8377v93;
                        C7190qj0.b(C7190qj0.a, enumC8377v94, 0.0f, 6);
                        throw th;
                    }
                }
                Gg3.i(obj);
            }
            int i5 = GE.c;
            interfaceC6123mk1.setValue(null);
        } else {
            Gg3.i(obj);
            C3710dj1 c3710dj1 = this.U;
            if (c3710dj1 == null) {
                return ug2;
            }
            int i6 = GE.c;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            Long l = (Long) interfaceC6123mk2.getValue();
            long j = c3710dj1.a;
            if (l != null && j == l.longValue()) {
                return ug2;
            }
            interfaceC6123mk2.setValue(new Long(j));
            GE.b(-1, this.Y);
            int i7 = c3710dj1.c;
            boolean z = i7 != 0;
            int i8 = c3710dj1.b;
            boolean z2 = ((i8 >> 15) & 3) == 3;
            if (((Number) this.Z.getValue()).intValue() >= 0) {
                enumC8377v92 = EnumC8377v92.T;
            } else if (z) {
                enumC8377v92 = EnumC8377v92.R;
            } else {
                enumC8377v92 = z2 ? EnumC8377v92.S : EnumC8377v92.Q;
            }
            if (z) {
                i = Build.VERSION.SDK_INT >= 30 ? 16 : 0;
            } else {
                i = 4;
            }
            this.V.performHapticFeedback(i);
            C8322uy1 c8322uy1 = this.a0;
            int iH = c8322uy1.h();
            C2505Yc c2505Yc2 = this.W;
            if (i8 != iH) {
                interfaceC6123mk1.setValue(c3710dj1);
                Float f3 = new Float(0.0f);
                this.S = enumC8377v92;
                this.T = 3;
                if (c2505Yc2.e(this, f3) == xu) {
                    return xu;
                }
                enumC8377v93 = enumC8377v92;
                c2505Yc = this.W;
                f2 = new Float(1.0f);
                rf2H2 = Ea3.h(300, 0, AbstractC6207n40.a, 2);
                this.S = enumC8377v93;
                this.T = 4;
                if (C2505Yc.c(c2505Yc, f2, rf2H2, null, this, 12) == xu) {
                    return xu;
                }
                enumC8377v94 = enumC8377v93;
                C7190qj0.b(C7190qj0.a, enumC8377v94, 0.0f, 6);
                int i9 = GE.c;
                interfaceC6123mk1.setValue(null);
                return ug2;
            }
            c8322uy1.i(0);
            C7190qj0.b(C7190qj0.a, enumC8377v92, 0.0f, 6);
            if (z) {
                int i10 = (i8 >> 6) & 63;
                interfaceC6123mk1.setValue(new C3710dj1(j, i10 | (i10 << 6), i7));
                Float f4 = new Float(0.55f);
                this.T = 1;
                if (c2505Yc2.e(this, f4) == xu) {
                    return xu;
                }
                f = new Float(1.0f);
                rf2H = Ea3.h(200, 0, null, 6);
                this.T = 2;
                if (C2505Yc.c(this.W, f, rf2H, null, this, 12) == xu) {
                    return xu;
                }
                int i11 = GE.c;
                interfaceC6123mk1.setValue(null);
            }
        }
        return ug2;
    }
}
