package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Kq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1107Kq0 {
    public static final Set a = B52.i(";", "&&", "||", "|", "&");

    public static String a(String str) {
        if (str.length() >= 2) {
            return ((str.charAt(0) == '\'' || str.charAt(0) == '\"') && AbstractC5868ln2.N(str) == str.charAt(0)) ? str.substring(1, str.length() - 1) : str;
        }
        return str;
    }
}
