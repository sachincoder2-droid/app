package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: renamed from: Gb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0633Gb2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ C3671db2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0633Gb2(Context context, C3671db2 c3671db2, String str, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = c3671db2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                String str = this.R.b;
                Context context = this.Q;
                if (!AbstractC1984Tb2.k(context, str)) {
                    AbstractC1984Tb2.g(context, this.S);
                }
                break;
            default:
                String str2 = this.R.b;
                Context context2 = this.Q;
                try {
                    ((ClipboardManager) context2.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Site link", str2));
                    break;
                } catch (Throwable unused) {
                }
                AbstractC1984Tb2.g(context2, this.S);
                break;
        }
        return UG2.a;
    }
}
