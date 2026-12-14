package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1421Nr extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ C5286jd2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1421Nr(C5286jd2 c5286jd2, Context context) {
        super(0);
        this.R = c5286jd2;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Intent type = new Intent("android.intent.action.SEND").setType("text/plain");
                C5286jd2 c5286jd2 = this.R;
                Intent intentPutExtra = type.putExtra("android.intent.extra.TEXT", AbstractC6079mb1.f("MAYA box \"", c5286jd2.b(), "\"\nBox ID: ", c5286jd2.a, "\n\nIn the Maya Home app (or Maya → Maya Home) choose \"Add with Box ID\", type this ID and the password I give you."));
                Context context = this.Q;
                try {
                    context.startActivity(Intent.createChooser(intentPutExtra, AbstractC8765wc3.h(context, R.string.toolsui_home_share_box_id, new Object[0])).addFlags(268435456));
                    break;
                } catch (Throwable unused) {
                }
                break;
            default:
                Context context2 = this.Q;
                Object systemService = context2.getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Box ID", this.R.a));
                }
                Toast.makeText(context2, AbstractC8765wc3.h(context2, R.string.toolsui_home_id_copied, new Object[0]), 0).show();
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1421Nr(Context context, C5286jd2 c5286jd2) {
        super(0);
        this.Q = context;
        this.R = c5286jd2;
    }
}
