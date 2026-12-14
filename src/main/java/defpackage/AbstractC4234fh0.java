package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: fh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4234fh0 {
    public static final List a = AbstractC6820pM.i(B52.i("name", "naam", "fullname", "full"), B52.i("phone", "mobile", "contact", "whatsapp", "tel"), B52.i("email", "mail", "e"), B52.i("message", "msg", "query", "comment", "comments", "details", "description", "sandesh"), B52.i("address", "pata"), B52.i("city", "shahar"), B52.i("pincode", "pin", "zip", "postal"), B52.i("subject", "topic"), B52.i("company", "organisation", "organization", "business"));

    public static ArrayList a(String str) {
        if (str == null) {
            str = "";
        }
        List listO = AbstractC0094Ax.o("[^\\p{L}\\p{N}]+", 0, AbstractC2951au1.g("([a-z])([A-Z])", str, "$1 $2").toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
