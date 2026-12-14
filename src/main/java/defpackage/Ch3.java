package defpackage;

import android.content.Context;
import android.content.UriPermission;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.compose.foundation.gestures.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ch3 {
    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(Context context) {
        Object nu1;
        Uri uriD = d(context);
        if (uriD == null) {
            return "Documents/Maya Code";
        }
        try {
            nu1 = AbstractC8606w13.c(context, DocumentsContract.buildDocumentUriUsingTree(uriD, DocumentsContract.getTreeDocumentId(uriD)), "_display_name");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str != null) {
            String str2 = AbstractC8011tn2.o(str) ^ true ? str : null;
            if (str2 != null) {
                return str2;
            }
        }
        return "Chuna hua folder";
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC6462o12 interfaceC6462o12, EnumC1855Rv1 enumC1855Rv1, boolean z, boolean z2, C6060mX c6060mX, C1703Qj1 c1703Qj1, C7639sQ c7639sQ) {
        InterfaceC0820Hw1 interfaceC0820Hw1;
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        C0612Fw1 c0612Fw1 = (C0612Fw1) c7639sQ.l(AbstractC0716Gw1.a);
        if (c0612Fw1 != null) {
            c7639sQ.b0(1586021609);
            boolean zG = c7639sQ.g(context) | c7639sQ.g(c0612Fw1);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C3935eb(context, c0612Fw1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            interfaceC0820Hw1 = (C3935eb) objQ;
        } else {
            c7639sQ.b0(1586120933);
            c7639sQ.r(false);
            interfaceC0820Hw1 = C6536oI.a0;
        }
        EnumC1855Rv1 enumC1855Rv2 = EnumC1855Rv1.O;
        InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(enumC1855Rv1 == enumC1855Rv2 ? AbstractC6000mI.c : AbstractC6000mI.b).k(interfaceC0820Hw1.m());
        boolean z3 = !z2;
        if (((EnumC8144uI0) c7639sQ.l(CQ.l)) == EnumC8144uI0.P && enumC1855Rv1 != enumC1855Rv2) {
            z3 = z2;
        }
        return a.b(interfaceC3170bi1K, interfaceC6462o12, enumC1855Rv1, interfaceC0820Hw1, z, z3, c6060mX, c1703Qj1, null);
    }

    public static Uri d(Context context) {
        Object nu1;
        String string = context.getSharedPreferences("maya_code_export", 0).getString("export_tree_uri", null);
        if (string != null) {
            if (!(!AbstractC8011tn2.o(string))) {
                string = null;
            }
            if (string != null) {
                try {
                    nu1 = Uri.parse(string);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                Uri uri = (Uri) nu1;
                if (uri == null) {
                    return null;
                }
                List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
                if (!persistedUriPermissions.isEmpty()) {
                    for (UriPermission uriPermission : persistedUriPermissions) {
                        if (AbstractC2894ag3.b(uriPermission.getUri(), uri) && uriPermission.isWritePermission()) {
                            return uri;
                        }
                    }
                }
                context.getSharedPreferences("maya_code_export", 0).edit().remove("export_tree_uri").apply();
            }
        }
        return null;
    }
}
