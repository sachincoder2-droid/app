package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: k91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5429k91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5020id2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5429k91(C5020id2 c5020id2, int i) {
        super(2);
        this.P = i;
        this.Q = c5020id2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strJ = AbstractC5952m63.j(R.string.toolsui_home_channel_label_title, new Object[]{String.valueOf(this.Q.b)}, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC6494o8.j("Ch ", this.Q.b), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
