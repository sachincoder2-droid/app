package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2105Ug extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2105Ug(C5303jh c5303jh, String str, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, int i) {
        super(2);
        this.V = c5303jh;
        this.W = str;
        this.Q = z;
        this.T = interfaceC0139Bi0;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC0035Ai1;
        this.X = interfaceC0035Ai2;
        this.Y = interfaceC0035Ai3;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.X;
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) this.Y;
                AbstractC3137bb3.d((C5303jh) this.V, (String) this.W, this.Q, this.T, this.R, this.S, interfaceC0035Ai0, interfaceC0035Ai1, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                ArrayList arrayList = (ArrayList) ((List) this.X);
                C7081qK0 c7081qK0 = (C7081qK0) this.T;
                AbstractC9264yU0.g((C5771lR2) this.V, (C0029Ag2) this.W, arrayList, this.Q, (C3644dV0) this.Y, this.R, this.S, c7081qK0, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.U | 1);
                C1121Kt2 c1121Kt2 = (C1121Kt2) this.T;
                C1121Kt2 c1121Kt3 = (C1121Kt2) ((InterfaceC0139Bi0) this.W);
                C1017Jt2 c1017Jt2 = (C1017Jt2) this.R;
                C1017Jt2 c1017Jt3 = (C1017Jt2) this.S;
                C1224Lt2 c1224Lt2 = (C1224Lt2) ((InterfaceC0555Fi0) this.Y);
                C1017Jt2 c1017Jt4 = (C1017Jt2) ((InterfaceC0035Ai0) this.X);
                AbstractC1536Ot2.a((AbstractC8575vu2) this.V, this.Q, c1121Kt2, c1121Kt3, c1017Jt2, c1017Jt3, c1224Lt2, c1017Jt4, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2105Ug(AbstractC8575vu2 abstractC8575vu2, boolean z, C1121Kt2 c1121Kt2, C1121Kt2 c1121Kt3, C1017Jt2 c1017Jt2, C1017Jt2 c1017Jt3, C1224Lt2 c1224Lt2, C1017Jt2 c1017Jt4, int i) {
        super(2);
        this.V = abstractC8575vu2;
        this.Q = z;
        this.T = c1121Kt2;
        this.W = c1121Kt3;
        this.R = c1017Jt2;
        this.S = c1017Jt3;
        this.Y = c1224Lt2;
        this.X = c1017Jt4;
        this.U = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2105Ug(C5771lR2 c5771lR2, C0029Ag2 c0029Ag2, ArrayList arrayList, boolean z, C3644dV0 c3644dV0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7081qK0 c7081qK0, int i) {
        super(2);
        this.V = c5771lR2;
        this.W = c0029Ag2;
        this.X = arrayList;
        this.Q = z;
        this.Y = c3644dV0;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC0035Ai1;
        this.T = c7081qK0;
        this.U = i;
    }
}
