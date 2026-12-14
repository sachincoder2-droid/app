package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class OZ0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C3454cm1 T;
    public final /* synthetic */ C5398k30 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OZ0(Context context, WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, int i) {
        super(1);
        this.P = i;
        this.Q = context;
        this.R = wu;
        this.S = str;
        this.T = c3454cm1;
        this.U = c5398k30;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        C3454cm1 c3454cm1 = this.T;
        String str = this.S;
        WU wu = this.R;
        C5398k30 c5398k30 = this.U;
        Context context = this.Q;
        switch (this.P) {
            case 0:
                H52 h52 = (H52) obj;
                EnumC8831wr2 enumC8831wr2 = h52.n;
                if (enumC8831wr2 == null) {
                    int i = h52.o;
                    if (i == 0) {
                        String str2 = h52.g;
                        if (str2 != null) {
                            J52.a.a(str2, h52.b == 2 ? h52.a : null);
                            if (!AbstractC8331v01.a.contains(str2)) {
                                U7.e(wu, str, c3454cm1, c5398k30, str2);
                            } else {
                                U7.n(wu, str, c3454cm1, c5398k30, str2);
                            }
                        }
                    } else if (AbstractC3274c62.a[AbstractC0094Ax.C(i)] == 1) {
                        C2713a11 c2713a11 = C2713a11.a;
                        C2713a11.k(context, null);
                    }
                } else if (!AbstractC3974ei3.c(context, enumC8831wr2)) {
                    Toast.makeText(context, AbstractC8765wc3.h(context, R.string.settings_core_search_open_failed, new Object[0]), 0).show();
                }
                break;
            case 1:
                GD0 gd0 = MayaForegroundService.T5;
                C3208br2 c3208br2 = O52.a;
                GD0.E(context, AbstractC6079mb1.e("Maya app ki settings me \"", AbstractC0094Ax.g((String) obj, 80), "\" kahan milega, aur kaise karu? Seedha batao kis page pe hai."));
                U7.n(wu, str, c3454cm1, c5398k30, "home");
                break;
            default:
                C2544Yl2 c2544Yl2 = AbstractC8125uD1.a;
                AbstractC8125uD1.a(context, (String) obj);
                U7.e(wu, str, c3454cm1, c5398k30, "photos_of");
                break;
        }
        return ug2;
    }
}
