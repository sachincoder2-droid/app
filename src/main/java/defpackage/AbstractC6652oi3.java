package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CallLog;
import android.provider.ContactsContract;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: oi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6652oi3 {
    public static ArrayList a(Context context) {
        String string;
        String string2;
        String string3;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1"}, null, null, "display_name");
        if (cursorQuery == null) {
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            try {
                String string4 = cursorQuery.getString(0);
                if (string4 != null && (string = AbstractC5868ln2.s0(string4).toString()) != null && (string2 = cursorQuery.getString(1)) != null && (string3 = AbstractC5868ln2.s0(string2).toString()) != null && string.length() != 0 && string3.length() != 0) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                FS fs = (FS) it.next();
                                if (AbstractC2894ag3.b(fs.a, string)) {
                                    if (AbstractC5868ln2.q0(10, Pattern.compile("\\D").matcher(fs.b).replaceAll("")).equals(AbstractC5868ln2.q0(10, Pattern.compile("\\D").matcher(string3).replaceAll("")))) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    arrayList.add(new FS(string, string3));
                    break;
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
        return arrayList;
    }

    public static String b(Context context, String str) {
        FS fs;
        KS ksL = l(context, str);
        HS hs = ksL instanceof HS ? (HS) ksL : null;
        if (hs == null || (fs = hs.a) == null) {
            return null;
        }
        return fs.a;
    }

    public static C8184uS0 c(FT0 ft0, int i, XW2 xw2) {
        int i2;
        List listH = ft0.h(i);
        if (listH.isEmpty()) {
            return new C8184uS0(i, -1, true);
        }
        if (listH.size() == 1) {
            return new C8184uS0(i, ((Number) listH.get(0)).intValue(), false);
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listH, 10));
        Iterator it = listH.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i2 = ft0.c;
            if (!zHasNext) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            C5911ly1 c5911ly1A = ft0.a(new C8184uS0(i, iIntValue, false));
            FT0 ft1 = (FT0) c5911ly1A.O;
            C8720wS0 c8720wS0 = (C8720wS0) c5911ly1A.P;
            arrayList.add(new YR0(iIntValue, ft0.j(i2, iIntValue), c8720wS0.d, ft1, c8720wS0));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((YR0) obj).e.e.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it3 = ((YR0) it2.next()).e.e.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            C5911ly1 c5911ly1 = (C5911ly1) it3.next();
            int iJ = ft0.j(((Number) c5911ly1.O).intValue(), ((Number) c5911ly1.P).intValue());
            while (it3.hasNext()) {
                C5911ly1 c5911ly2 = (C5911ly1) it3.next();
                int iJ2 = ft0.j(((Number) c5911ly2.O).intValue(), ((Number) c5911ly2.P).intValue());
                if (iJ < iJ2) {
                    iJ = iJ2;
                }
            }
            while (it2.hasNext()) {
                Iterator it4 = ((YR0) it2.next()).e.e.iterator();
                if (!it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                C5911ly1 c5911ly3 = (C5911ly1) it4.next();
                int iJ3 = ft0.j(((Number) c5911ly3.O).intValue(), ((Number) c5911ly3.P).intValue());
                while (it4.hasNext()) {
                    C5911ly1 c5911ly4 = (C5911ly1) it4.next();
                    int iJ4 = ft0.j(((Number) c5911ly4.O).intValue(), ((Number) c5911ly4.P).intValue());
                    if (iJ3 < iJ4) {
                        iJ3 = iJ4;
                    }
                }
                if (iJ < iJ3) {
                    iJ = iJ3;
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                Iterator it5 = ((YR0) obj2).e.e.iterator();
                if (!it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                C5911ly1 c5911ly5 = (C5911ly1) it5.next();
                int iJ5 = ft0.j(((Number) c5911ly5.O).intValue(), ((Number) c5911ly5.P).intValue());
                while (it5.hasNext()) {
                    C5911ly1 c5911ly6 = (C5911ly1) it5.next();
                    int iJ6 = ft0.j(((Number) c5911ly6.O).intValue(), ((Number) c5911ly6.P).intValue());
                    if (iJ5 < iJ6) {
                        iJ5 = iJ6;
                    }
                }
                if (iJ5 == iJ) {
                    arrayList3.add(obj2);
                }
            }
            return d(i, xw2, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((YR0) obj3).c == 56) {
                arrayList4.add(obj3);
            }
        }
        C8184uS0 c8184uS0D = d(i, xw2, arrayList4);
        if (c8184uS0D != null) {
            return c8184uS0D;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList) {
            YR0 yr0 = (YR0) obj4;
            int i3 = yr0.b;
            if (i3 >= 0 && h(ft0, i2, i3) && !h(yr0.d, i2, yr0.c)) {
                arrayList5.add(obj4);
            }
        }
        C8184uS0 c8184uS0D2 = d(i, xw2, arrayList5);
        if (c8184uS0D2 != null) {
            return c8184uS0D2;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : arrayList) {
            if (((YR0) obj5).b == -1) {
                arrayList6.add(obj5);
            }
        }
        C8184uS0 c8184uS0D3 = d(i, xw2, arrayList6);
        if (c8184uS0D3 != null) {
            return c8184uS0D3;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj6 : arrayList) {
            YR0 yr1 = (YR0) obj6;
            if (!h(yr1.d, i2, yr1.c)) {
                arrayList7.add(obj6);
            }
        }
        if (!arrayList7.isEmpty()) {
            Iterator it6 = arrayList7.iterator();
            if (!it6.hasNext()) {
                throw new NoSuchElementException();
            }
            int i4 = ((YR0) it6.next()).b;
            while (it6.hasNext()) {
                int i5 = ((YR0) it6.next()).b;
                if (i4 < i5) {
                    i4 = i5;
                }
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj7 : arrayList7) {
                if (((YR0) obj7).b == i4) {
                    arrayList8.add(obj7);
                }
            }
            return d(i, xw2, arrayList8);
        }
        Iterator it7 = arrayList.iterator();
        if (!it7.hasNext()) {
            throw new NoSuchElementException();
        }
        int i6 = ((YR0) it7.next()).b;
        while (it7.hasNext()) {
            int i7 = ((YR0) it7.next()).b;
            if (i6 < i7) {
                i6 = i7;
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj8 : arrayList) {
            if (((YR0) obj8).b == i6) {
                arrayList9.add(obj8);
            }
        }
        return d(i, xw2, arrayList9);
    }

    public static final C8184uS0 d(int i, XW2 xw2, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C8184uS0(i, ((YR0) arrayList.get(xw2.g(0, arrayList.size()))).a, false);
    }

    public static ArrayList e(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(n((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static int f(String str, String str2) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return 1;
        }
        if (string.equalsIgnoreCase(AbstractC5868ln2.s0(str2).toString())) {
            return 2;
        }
        String strN = n(str2);
        if (strN.length() == 0) {
            return 3;
        }
        if (n(string).equals(strN)) {
            return 2;
        }
        ArrayList arrayListE = e(string);
        if (arrayListE.size() != 1) {
            return 3;
        }
        String str3 = (String) arrayListE.get(0);
        if (AbstractC3969eh3.c(str3, strN)) {
            return 2;
        }
        return ((AbstractC8011tn2.l(string, "…", false) || AbstractC8011tn2.l(string, "...", false)) && str3.length() >= 3 && AbstractC8011tn2.u(strN, str3, false)) ? 2 : 3;
    }

    public static boolean g(Context context) {
        return AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0;
    }

    public static boolean h(FT0 ft0, int i, int i2) {
        if (i2 >= 0 && i2 < 51) {
            Set set = FT0.g;
            int iB = C6718oz0.b(ft0.c(i), i2);
            if (FT0.h.contains(Integer.valueOf(iB))) {
                return false;
            }
            for (int i3 = 0; i3 < ft0.a; i3++) {
                if (i3 != i) {
                    ZR0 zr0C = ft0.c(i3);
                    for (int i4 = 0; i4 < 4; i4++) {
                        int iJ = ft0.j(i3, i4);
                        if (iJ >= 0 && iJ < 51) {
                            Set set2 = FT0.g;
                            int iB2 = ((iB - C6718oz0.b(zr0C, iJ)) + 52) % 52;
                            if (1 <= iB2 && iB2 < 7 && iJ + iB2 <= 50) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String i(Context context) {
        if (AbstractC4986iW.d(context, "android.permission.READ_CALL_LOG") != 0) {
            return null;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "type", "date"}, null, null, "date DESC");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        int i = cursorQuery.getInt(1);
                        if (i == 1 || i == 3 || i == 5) {
                            if (System.currentTimeMillis() - cursorQuery.getLong(2) > 30000) {
                                AbstractC8254uh3.a(cursorQuery, null);
                                return null;
                            }
                            String string = cursorQuery.getString(0);
                            String string2 = string != null ? AbstractC5868ln2.s0(string).toString() : null;
                            if (string2 != null && string2.length() != 0) {
                                AbstractC8254uh3.a(cursorQuery, null);
                                return string2;
                            }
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
        return null;
    }

    public static String j(Context context, String str) {
        Object next;
        if (AbstractC8011tn2.o(str) || !g(context)) {
            return null;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(0);
                        String string2 = string != null ? AbstractC5868ln2.s0(string).toString() : null;
                        if (string2 != null && string2.length() != 0) {
                            AbstractC8254uh3.a(cursorQuery, null);
                            return string2;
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
        } catch (Exception unused) {
        }
        Iterator it = a(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC5868ln2.q0(10, Pattern.compile("\\D").matcher(((FS) next).b).replaceAll("")).equals(AbstractC5868ln2.q0(10, Pattern.compile("\\D").matcher(str).replaceAll(""))));
        FS fs = (FS) next;
        if (fs != null) {
            return fs.a;
        }
        return null;
    }

    public static List k(Context context, String str) {
        Object nu1;
        boolean zG = g(context);
        Q50 q50 = Q50.O;
        if (!zG) {
            return q50;
        }
        try {
            List list = C8451vS.a;
            nu1 = C8451vS.c(str, a(context));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = q50;
        if (!(nu1 instanceof NU1)) {
            obj = nu1;
        }
        return (List) obj;
    }

    public static KS l(Context context, String str) {
        KS ksB;
        if (!g(context)) {
            return IS.a;
        }
        ArrayList arrayListA = a(context);
        boolean zIsEmpty = arrayListA.isEmpty();
        JS js = JS.a;
        if (zIsEmpty) {
            return js;
        }
        List list = C8451vS.a;
        if (arrayListA.isEmpty()) {
            return js;
        }
        KS ksG = C8451vS.g(str, arrayListA);
        if (!(ksG instanceof JS)) {
            return ksG;
        }
        String strB = AbstractC8535vk2.b(str);
        if (strB != null) {
            KS ksG2 = C8451vS.g(strB, arrayListA);
            ArrayList arrayListK = C8451vS.k(strB);
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListK) {
                String str2 = (String) obj;
                int i = 0;
                while (true) {
                    if (i >= str2.length()) {
                        arrayList.add(obj);
                        break;
                    }
                    if (!Character.isDigit(str2.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
            if (ksG2 instanceof HS) {
                if (C8451vS.k(((HS) ksG2).a.a).containsAll(arrayList)) {
                    return ksG2;
                }
            } else if (ksG2 instanceof GS) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : ((GS) ksG2).a) {
                    if (C8451vS.k(((FS) obj2).a).containsAll(arrayList)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    return new GS(arrayList2);
                }
            }
        }
        String strC = AbstractC8535vk2.c(str);
        if (strC == null) {
            return ksG;
        }
        if (C8451vS.e(strC) != null) {
            ksB = C8451vS.g(strC, arrayListA);
            if (ksB instanceof HS) {
                ksB = new GS(Collections.singletonList(((HS) ksB).a));
            }
        } else {
            ksB = C8451vS.b(strC, arrayListA, false);
            if (ksB instanceof HS) {
                HS hs = (HS) ksB;
                if (hs.b < 0.92f) {
                    ksB = new GS(Collections.singletonList(hs.a));
                }
            }
        }
        return ksB;
    }

    public static String m(String str) {
        List listD0 = AbstractC5868ln2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', 160}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static String n(String str) {
        String strM = m(str);
        int length = strM.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = !Character.isLetterOrDigit(strM.charAt(!z ? i : length));
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return m(strM.subSequence(i, length + 1).toString());
    }
}
