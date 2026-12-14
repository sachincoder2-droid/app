package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: n31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6203n31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6203n31(MayaForegroundService mayaForegroundService, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6203n31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6203n31(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context applicationContext = this.S.getApplicationContext();
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(this.T, C1088Kl1.c), 400);
        if (listL0.isEmpty()) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ContentResolver contentResolver = applicationContext.getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String[] strArr = {"_display_name", "_data", "date_added"};
            String str = "_id IN (" + AbstractC6552oM.Q(listL0, ",", null, null, C9557za1.m0, 30) + ")";
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL0, 10));
            Iterator it = listL0.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it.next()).longValue()));
            }
            Cursor cursorQuery = contentResolver.query(uri, strArr, str, (String[]) arrayList2.toArray(new String[0]), null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(1);
                        if (string != null) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(2));
                            String string2 = cursorQuery.getString(0);
                            if (string2 == null) {
                                string2 = AbstractC5868ln2.j0(string, '/', string);
                            }
                            arrayList.add(new C7866tF2(lValueOf, string2, string));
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
        } catch (Exception unused) {
        }
        List<C7866tF2> listL1 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new C6793pF0(18)), 5);
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listL1, 10));
        for (C7866tF2 c7866tF2 : listL1) {
            arrayList3.add(new C5911ly1(c7866tF2.P, c7866tF2.Q));
        }
        return arrayList3;
    }
}
