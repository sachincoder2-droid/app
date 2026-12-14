package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class NM2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ CG2 U;
    public final /* synthetic */ S72 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ C5412k6 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC0035Ai0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM2(boolean z, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, CG2 cg2, S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, C5412k6 c5412k6, InterfaceC6123mk1 interfaceC6123mk9, C1833Rq c1833Rq) {
        super(0);
        this.P = z;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = cg2;
        this.V = s72;
        this.W = context;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
        this.Z = interfaceC6123mk6;
        this.a0 = interfaceC6123mk7;
        this.b0 = interfaceC6123mk8;
        this.c0 = c5412k6;
        this.d0 = interfaceC6123mk9;
        this.e0 = c1833Rq;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        WU wu = this.Q;
        boolean z = this.P;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        if (z) {
            ArrayList arrayList = AbstractC6827pN2.a;
            interfaceC6123mk1.setValue(null);
            AbstractC6827pN2.i((C3639dU) wu, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, true);
        } else {
            ArrayList arrayList2 = AbstractC6827pN2.a;
            this.b0.setValue(Boolean.TRUE);
            interfaceC6123mk1.setValue(null);
            C1833Rq c1833Rq = (C1833Rq) this.e0;
            AbstractC5030if3.f(wu, null, 0, new MM2(this.V, this.U, this.X, this.W, this.c0, this.Y, this.d0, this.b0, this.R, this.P, (C3639dU) wu, c1833Rq, this.a0, null), 3);
        }
        return UG2.a;
    }
}
