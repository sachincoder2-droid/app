package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: iq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5075iq0 {
    public static volatile C3718dl1 a;
    public static volatile long b;
    public static volatile PV2 c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static final AtomicBoolean f = new AtomicBoolean(false);

    public static List a(Context context) {
        if (AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") != 0) {
            return Q50.O;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Cursor cursorQuery = context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"display_name"}, null, null, "starred DESC, display_name");
        if (cursorQuery != null) {
            while (true) {
                try {
                    if (!cursorQuery.moveToNext() || linkedHashSet.size() >= 2000) {
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = string != null ? AbstractC5868ln2.s0(string).toString() : null;
                    if (string2 != null && string2.length() != 0) {
                        linkedHashSet.add(string2);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            AbstractC8254uh3.a(cursorQuery, null);
        }
        return AbstractC6552oM.q0(linkedHashSet);
    }
}
