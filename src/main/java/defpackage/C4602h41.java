package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: renamed from: h41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4602h41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ ContentResolver T;
    public final /* synthetic */ Uri U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4602h41(ContentResolver contentResolver, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = contentResolver;
        this.U = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4602h41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4602h41 c4602h41 = new C4602h41(this.T, this.U, interfaceC4174fU);
        c4602h41.S = obj;
        return c4602h41;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            Cursor cursorQuery = this.T.query(this.U, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    nu1 = (columnIndex < 0 || !cursorQuery.moveToFirst()) ? null : cursorQuery.getString(columnIndex);
                    AbstractC8254uh3.a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
