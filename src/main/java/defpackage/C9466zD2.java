package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: zD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9466zD2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FD2 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ C8322uy1 e0;
    public final /* synthetic */ C8322uy1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9466zD2(FD2 fd2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, C8322uy1 c8322uy1, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk13, int i) {
        super(1);
        this.P = i;
        this.Q = fd2;
        this.R = context;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = interfaceC6123mk10;
        this.c0 = interfaceC6123mk11;
        this.d0 = interfaceC6123mk12;
        this.e0 = c8322uy1;
        this.f0 = c8322uy2;
        this.g0 = interfaceC6123mk13;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        Context context = this.R;
        FD2 fd2 = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                interfaceC6123mk1.setValue(bool);
                AbstractC6494o8.p(fd2.b, "master", zBooleanValue);
                if (!zBooleanValue) {
                    fd2.f(false);
                }
                GD0 gd0 = MayaForegroundService.T5;
                GD0.w(context);
                Qb3.c(this.Q, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                interfaceC6123mk1.setValue(bool2);
                fd2.f(zBooleanValue2);
                GD0 gd1 = MayaForegroundService.T5;
                GD0.w(context);
                Qb3.c(this.Q, this.T, this.S, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue3 = bool3.booleanValue();
                interfaceC6123mk1.setValue(bool3);
                fd2.g(zBooleanValue3);
                GD0 gd2 = MayaForegroundService.T5;
                GD0.w(context);
                Qb3.c(this.Q, this.T, this.U, this.S, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
                break;
        }
        return ug2;
    }
}
