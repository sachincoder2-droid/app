package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: d31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3526d31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3526d31(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3526d31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3526d31(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        HashMap map;
        int i = 1;
        Gg3.i(obj);
        Uri uri = AbstractC1998Tf0.a;
        Context context = this.S;
        String str = Build.VERSION.SDK_INT >= 29 ? "relative_path" : "_data";
        String[] strArr = {"bucket_id", "bucket_display_name", str};
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        try {
            map = map3;
            try {
                Cursor cursorQuery = context.getContentResolver().query(AbstractC1998Tf0.a, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("bucket_id");
                        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("bucket_display_name");
                        int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow(str);
                        while (cursorQuery.moveToNext()) {
                            long j = cursorQuery.getLong(columnIndexOrThrow);
                            Long lValueOf = Long.valueOf(j);
                            Integer num = (Integer) map2.get(Long.valueOf(j));
                            if (num == null) {
                                num = 0;
                            }
                            map2.put(lValueOf, Integer.valueOf(num.intValue() + i));
                            if (!map.containsKey(Long.valueOf(j))) {
                                String string = cursorQuery.getString(columnIndexOrThrow2);
                                if (string == null) {
                                    string = "";
                                }
                                String string2 = cursorQuery.getString(columnIndexOrThrow3);
                                if (string2 == null) {
                                    string2 = "";
                                }
                                if (Build.VERSION.SDK_INT < 29) {
                                    String strN0 = AbstractC5868ln2.n0(string2, '/', "");
                                    string2 = (AbstractC8011tn2.u(strN0, "/storage/emulated/0/", false) ? AbstractC5868ln2.X("/storage/emulated/0/", strN0) : AbstractC5868ln2.x0(strN0, '/')) + "/";
                                }
                                Long lValueOf2 = Long.valueOf(j);
                                if (AbstractC8011tn2.o(string)) {
                                    String strV0 = AbstractC5868ln2.v0(string2, '/');
                                    string = AbstractC5868ln2.j0(strV0, '/', strV0);
                                }
                                map.put(lValueOf2, new C5911ly1(string, string2));
                                i = 1;
                            }
                        }
                        AbstractC8254uh3.a(cursorQuery, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            map = map3;
        }
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            int iIntValue = ((Number) entry.getValue()).intValue();
            C5911ly1 c5911ly1 = (C5911ly1) map.get(Long.valueOf(jLongValue));
            if (c5911ly1 == null) {
                c5911ly1 = new C5911ly1("", "");
            }
            arrayList.add(new C2206Vf0(iIntValue, jLongValue, (String) c5911ly1.O, (String) c5911ly1.P));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!AbstractC8011tn2.o(((C2206Vf0) obj2).b)) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC6552oM.k0(arrayList2, new BT(15));
    }
}
