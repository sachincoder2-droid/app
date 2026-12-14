package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.util.Map;

/* JADX INFO: renamed from: sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7748sp extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7748sp(C0950Jd c0950Jd, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, Map map, InterfaceC9499zM interfaceC9499zM, int i4) {
        super(2);
        this.V = c0950Jd;
        this.W = interfaceC3170bi1;
        this.X = za2;
        this.Y = interfaceC0139Bi0;
        this.Q = i;
        this.T = z;
        this.R = i2;
        this.S = i3;
        this.Z = map;
        this.a0 = interfaceC9499zM;
        this.U = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                int i = this.R;
                int i2 = this.S;
                Cc3.a((C0950Jd) this.V, (InterfaceC3170bi1) this.W, (ZA2) this.X, (InterfaceC0139Bi0) this.Y, this.Q, this.T, i, i2, (Map) this.Z, (InterfaceC9499zM) this.a0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                FR2 fr2 = (FR2) ((InterfaceC0035Ai0) this.Z);
                FR2 fr3 = (FR2) ((InterfaceC0035Ai0) this.a0);
                WatchmanActivity.m((WatchmanActivity) this.V, this.Q, this.R, (String) this.W, this.S, (Integer) this.X, (String) this.Y, this.T, fr2, fr3, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7748sp(WatchmanActivity watchmanActivity, int i, int i2, String str, int i3, Integer num, String str2, boolean z, FR2 fr2, FR2 fr3, int i4) {
        super(2);
        this.V = watchmanActivity;
        this.Q = i;
        this.R = i2;
        this.W = str;
        this.S = i3;
        this.X = num;
        this.Y = str2;
        this.T = z;
        this.Z = fr2;
        this.a0 = fr3;
        this.U = i4;
    }
}
