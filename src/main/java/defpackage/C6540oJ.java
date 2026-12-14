package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: oJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6540oJ extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3064bK Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6540oJ(C3064bK c3064bK, int i) {
        super(2);
        this.P = i;
        this.Q = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(this.Q.b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_code_delete_body, new Object[]{this.Q.b}, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(this.Q.j.length() > 0 ? PU1.c(c7639sQ3, -1997958280, R.string.toolsui_sites_update_title, c7639sQ3, false) : PU1.c(c7639sQ3, -1997955815, R.string.toolsui_sites_publish_title, c7639sQ3, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
