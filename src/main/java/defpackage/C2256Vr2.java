package defpackage;

import android.database.Cursor;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: Vr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2256Vr2 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public C2256Vr2(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public static final C2256Vr2 a(C7715sh0 c7715sh0, String str) {
        Map mapB;
        C8893x52 c8893x52A;
        C8893x52 c8893x52;
        int i;
        int i2;
        Throwable th;
        C2152Ur2 c2152Ur2;
        C7715sh0 c7715sh1 = c7715sh0;
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str);
        String str2 = "`)";
        sb.append("`)");
        Cursor cursorO = c7715sh1.O(sb.toString());
        try {
            String str3 = "name";
            if (cursorO.getColumnCount() <= 0) {
                mapB = R50.O;
                AbstractC8254uh3.a(cursorO, null);
            } else {
                int columnIndex = cursorO.getColumnIndex("name");
                int columnIndex2 = cursorO.getColumnIndex("type");
                int columnIndex3 = cursorO.getColumnIndex("notnull");
                int columnIndex4 = cursorO.getColumnIndex("pk");
                int columnIndex5 = cursorO.getColumnIndex("dflt_value");
                FU0 fu0 = new FU0();
                while (cursorO.moveToNext()) {
                    String string = cursorO.getString(columnIndex);
                    fu0.put(string, new C1840Rr2(cursorO.getInt(columnIndex4), 2, string, cursorO.getString(columnIndex2), cursorO.getString(columnIndex5), cursorO.getInt(columnIndex3) != 0));
                }
                mapB = fu0.b();
                AbstractC8254uh3.a(cursorO, null);
            }
            Cursor cursorO2 = c7715sh1.O("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorO2.getColumnIndex("id");
                int columnIndex7 = cursorO2.getColumnIndex("seq");
                int columnIndex8 = cursorO2.getColumnIndex("table");
                int columnIndex9 = cursorO2.getColumnIndex("on_delete");
                int columnIndex10 = cursorO2.getColumnIndex("on_update");
                int columnIndex11 = cursorO2.getColumnIndex("id");
                int columnIndex12 = cursorO2.getColumnIndex("seq");
                int columnIndex13 = cursorO2.getColumnIndex("from");
                int columnIndex14 = cursorO2.getColumnIndex("to");
                C3348cO0 c3348cO0 = new C3348cO0();
                while (cursorO2.moveToNext()) {
                    c3348cO0.add(new C2048Tr2(cursorO2.getInt(columnIndex11), cursorO2.getInt(columnIndex12), cursorO2.getString(columnIndex13), cursorO2.getString(columnIndex14)));
                    mapB = mapB;
                    str3 = str3;
                    columnIndex11 = columnIndex11;
                    columnIndex12 = columnIndex12;
                    columnIndex13 = columnIndex13;
                }
                Map map = mapB;
                String str4 = str3;
                List listJ0 = AbstractC6552oM.j0(AbstractC6820pM.c(c3348cO0));
                cursorO2.moveToPosition(-1);
                C8893x52 c8893x53 = new C8893x52();
                while (cursorO2.moveToNext()) {
                    if (cursorO2.getInt(columnIndex7) == 0) {
                        int i3 = cursorO2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<C2048Tr2> arrayList3 = new ArrayList();
                        for (Object obj : listJ0) {
                            List list = listJ0;
                            if (((C2048Tr2) obj).O == i3) {
                                arrayList3.add(obj);
                            }
                            listJ0 = list;
                        }
                        List list2 = listJ0;
                        for (C2048Tr2 c2048Tr2 : arrayList3) {
                            arrayList.add(c2048Tr2.Q);
                            arrayList2.add(c2048Tr2.R);
                        }
                        c8893x53.add(new C1944Sr2(cursorO2.getString(columnIndex8), cursorO2.getString(columnIndex9), cursorO2.getString(columnIndex10), arrayList, arrayList2));
                        listJ0 = list2;
                    }
                }
                C8893x52 c8893x52A2 = B52.a(c8893x53);
                AbstractC8254uh3.a(cursorO2, null);
                Cursor cursorO3 = c7715sh1.O("PRAGMA index_list(`" + str + "`)");
                String str5 = str4;
                try {
                    int columnIndex15 = cursorO3.getColumnIndex(str5);
                    int columnIndex16 = cursorO3.getColumnIndex("origin");
                    int columnIndex17 = cursorO3.getColumnIndex("unique");
                    if (columnIndex15 == -1 || columnIndex16 == -1 || columnIndex17 == -1) {
                        c8893x52A = null;
                        AbstractC8254uh3.a(cursorO3, null);
                    } else {
                        C8893x52 c8893x54 = new C8893x52();
                        while (cursorO3.moveToNext()) {
                            if ("c".equals(cursorO3.getString(columnIndex16))) {
                                String string2 = cursorO3.getString(columnIndex15);
                                boolean z = cursorO3.getInt(columnIndex17) == 1;
                                Cursor cursorO4 = c7715sh1.O("PRAGMA index_xinfo(`" + string2 + str2);
                                try {
                                    int columnIndex18 = cursorO4.getColumnIndex("seqno");
                                    int columnIndex19 = cursorO4.getColumnIndex("cid");
                                    int columnIndex20 = cursorO4.getColumnIndex(str5);
                                    int columnIndex21 = cursorO4.getColumnIndex("desc");
                                    String str6 = str5;
                                    if (columnIndex18 == -1 || columnIndex19 == -1 || columnIndex20 == -1 || columnIndex21 == -1) {
                                        i = columnIndex15;
                                        i2 = columnIndex16;
                                        th = null;
                                        AbstractC8254uh3.a(cursorO4, null);
                                        c2152Ur2 = null;
                                    } else {
                                        TreeMap treeMap = new TreeMap();
                                        TreeMap treeMap2 = new TreeMap();
                                        while (cursorO4.moveToNext()) {
                                            if (cursorO4.getInt(columnIndex19) >= 0) {
                                                int i4 = cursorO4.getInt(columnIndex18);
                                                int i5 = columnIndex15;
                                                String string3 = cursorO4.getString(columnIndex20);
                                                int i6 = columnIndex21;
                                                String str7 = cursorO4.getInt(columnIndex21) > 0 ? "DESC" : "ASC";
                                                int i7 = columnIndex16;
                                                treeMap.put(Integer.valueOf(i4), string3);
                                                treeMap2.put(Integer.valueOf(i4), str7);
                                                columnIndex15 = i5;
                                                columnIndex16 = i7;
                                                columnIndex21 = i6;
                                            }
                                        }
                                        i = columnIndex15;
                                        i2 = columnIndex16;
                                        c2152Ur2 = new C2152Ur2(string2, z, AbstractC6552oM.q0(treeMap.values()), AbstractC6552oM.q0(treeMap2.values()));
                                        AbstractC8254uh3.a(cursorO4, null);
                                        th = null;
                                    }
                                    if (c2152Ur2 == null) {
                                        AbstractC8254uh3.a(cursorO3, th);
                                        c8893x52 = null;
                                        return new C2256Vr2(str, map, c8893x52A2, c8893x52);
                                    }
                                    c8893x54.add(c2152Ur2);
                                    c7715sh1 = c7715sh0;
                                    str5 = str6;
                                    str2 = str2;
                                    columnIndex15 = i;
                                    columnIndex16 = i2;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        AbstractC8254uh3.a(cursorO4, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        c8893x52A = B52.a(c8893x54);
                        AbstractC8254uh3.a(cursorO3, null);
                    }
                    c8893x52 = c8893x52A;
                    return new C2256Vr2(str, map, c8893x52A2, c8893x52);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        AbstractC8254uh3.a(cursorO3, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    AbstractC8254uh3.a(cursorO2, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                AbstractC8254uh3.a(cursorO, th8);
                throw th9;
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2256Vr2)) {
            return false;
        }
        C2256Vr2 c2256Vr2 = (C2256Vr2) obj;
        if (!AbstractC2894ag3.b(this.a, c2256Vr2.a) || !AbstractC2894ag3.b(this.b, c2256Vr2.b) || !AbstractC2894ag3.b(this.c, c2256Vr2.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = c2256Vr2.d) == null) {
            return true;
        }
        return AbstractC2894ag3.b(set2, set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
