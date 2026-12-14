package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;
import java.io.File;

/* JADX INFO: renamed from: r10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7263r10 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ T00 R;
    public final /* synthetic */ File S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7263r10(Context context, T00 t00, File file, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = t00;
        this.S = file;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        switch (this.P) {
            case 0:
                Context context = this.Q;
                try {
                    T00 t00 = this.R;
                    File file = this.S;
                    t00.getClass();
                    context.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(t00.j(file), T00.d(file)).addFlags(268435457).addFlags(268435456));
                    break;
                } catch (Exception unused) {
                    Toast.makeText(context, AbstractC8765wc3.h(context, R.string.settings_safety_docs_no_app_open, new Object[0]), 0).show();
                }
                return UG2.a;
            default:
                UG2 ug2 = UG2.a;
                Context context2 = this.Q;
                T00 t01 = this.R;
                File file2 = this.S;
                try {
                    t01.getClass();
                    context2.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType(T00.d(file2)).putExtra("android.intent.extra.STREAM", t01.j(file2)).putExtra("android.intent.extra.SUBJECT", file2.getName()).addFlags(1), "Document bhejo").addFlags(268435456));
                    nu1 = ug2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (OU1.a(nu1) != null) {
                    Toast.makeText(context2, AbstractC8765wc3.h(context2, R.string.settings_safety_docs_share_failed, new Object[0]), 0).show();
                }
                return ug2;
        }
    }
}
