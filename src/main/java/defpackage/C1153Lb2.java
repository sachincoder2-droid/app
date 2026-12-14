package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: renamed from: Lb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1153Lb2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC9027xb2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1153Lb2(Context context, C8223ub2 c8223ub2, String str, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = c8223ub2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        String str = this.S;
        Context context = this.Q;
        InterfaceC9027xb2 interfaceC9027xb2 = this.R;
        switch (this.P) {
            case 0:
                if (!AbstractC1984Tb2.k(context, ((C8223ub2) interfaceC9027xb2).d)) {
                    AbstractC1984Tb2.g(context, str);
                }
                break;
            default:
                String str2 = ((C8223ub2) interfaceC9027xb2).d;
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                try {
                    ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Site link", str2));
                    break;
                } catch (Throwable unused) {
                }
                AbstractC1984Tb2.g(context, str);
                break;
        }
        return ug2;
    }
}
