package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: b01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2976b01 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3454cm1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ S72 S;
    public final /* synthetic */ EnumC4104fC1 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C5398k30 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ Context d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ WM0 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2976b01(C3454cm1 c3454cm1, boolean z, boolean z2, S72 s72, EnumC4104fC1 enumC4104fC1, C7121qU0 c7121qU0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, WU wu, String str, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk3, boolean z3, long j, Context context, InterfaceC6123mk1 interfaceC6123mk4, WM0 wm0) {
        super(2);
        this.P = c3454cm1;
        this.Q = z;
        this.R = z2;
        this.S = s72;
        this.T = enumC4104fC1;
        this.U = c7121qU0;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = wu;
        this.Y = str;
        this.Z = c5398k30;
        this.a0 = interfaceC6123mk3;
        this.b0 = z3;
        this.c0 = j;
        this.d0 = context;
        this.e0 = interfaceC6123mk4;
        this.f0 = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1A = C2527Yh1.b;
            FillElement fillElement = d.c;
            if (this.Q || this.R) {
                interfaceC3170bi1A = AbstractC5673l42.a(interfaceC3170bi1A, C3640dU0.r0);
            }
            InterfaceC3170bi1 interfaceC3170bi1K = fillElement.k(interfaceC3170bi1A);
            WM0 wm0 = this.f0;
            C7121qU0 c7121qU0 = (C7121qU0) this.U;
            S72 s72 = this.S;
            EnumC4104fC1 enumC4104fC1 = this.T;
            InterfaceC6123mk1 interfaceC6123mk1 = this.V;
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            WU wu = this.X;
            String str = this.Y;
            C3454cm1 c3454cm1 = this.P;
            U63.b(c3454cm1, interfaceC3170bi1K, null, null, null, null, null, null, new C2708a01(s72, enumC4104fC1, c7121qU0, interfaceC6123mk1, interfaceC6123mk2, wu, str, c3454cm1, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, wm0), c7639sQ, 56);
        }
        return UG2.a;
    }
}
