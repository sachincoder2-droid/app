package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.ArrayList;

/* JADX INFO: renamed from: oT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6583oT2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ET2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6583oT2(ET2 et2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = et2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6583oT2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6583oT2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.S.a;
        String str = this.T;
        try {
            if (AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") != 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "display_name", "data1"}, "mimetype = ? AND display_name = ? COLLATE NOCASE", new String[]{"vnd.android.cursor.item/vnd.com.whatsapp.profile", AbstractC5868ln2.s0(str).toString()}, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext() && arrayList.size() < 20) {
                    try {
                        long j = cursorQuery.getLong(0);
                        String string = cursorQuery.getString(1);
                        String str2 = "";
                        if (string == null) {
                            string = "";
                        }
                        String string2 = cursorQuery.getString(2);
                        if (string2 != null) {
                            str2 = string2;
                        }
                        arrayList.add(new C9246yP2(j, string, str2));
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
            nu1 = Jf3.b(str, arrayList);
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return (String) (nu1 instanceof NU1 ? null : nu1);
    }
}
