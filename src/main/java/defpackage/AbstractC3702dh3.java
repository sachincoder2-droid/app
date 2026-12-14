package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;

/* JADX INFO: renamed from: dh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3702dh3 {
    public static final long a(int i) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException("The span value should be higher than 0".toString());
    }

    public static boolean b(Context context, String str) {
        Object nu1;
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).addFlags(268435456));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z = !(nu1 instanceof NU1);
        if (!z) {
            String strX = AbstractC5868ln2.X("mailto:", str);
            try {
                ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya", strX));
                Toast.makeText(context, AbstractC8765wc3.h(context, R.string.shell_comp_link_copied, strX), 1).show();
            } catch (Throwable unused) {
            }
        }
        return z;
    }
}
