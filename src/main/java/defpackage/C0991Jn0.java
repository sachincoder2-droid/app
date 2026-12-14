package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: Jn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0991Jn0 implements TJ0 {
    public final /* synthetic */ int O;
    public int P;
    public Object Q;
    public Object R;

    public /* synthetic */ C0991Jn0(char c, int i) {
        this.O = i;
    }

    public static void g(String str) {
        if (AbstractC8011tn2.n(str, ":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = AbstractC2894ag3.c(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception unused) {
        }
    }

    public void a(int i, MJ0 mj0) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("size should be >=0, but was ", i).toString());
        }
        if (i == 0) {
            return;
        }
        C9192yC0 c9192yC0 = new C9192yC0(this.P, i, mj0);
        this.P += i;
        ((C8266uk1) this.Q).c(c9192yC0);
    }

    @Override // defpackage.TJ0
    public int b(Object obj) {
        C2431Xj1 c2431Xj1 = (C2431Xj1) this.Q;
        int iC = c2431Xj1.c(obj);
        if (iC >= 0) {
            return c2431Xj1.c[iC];
        }
        return -1;
    }

    public void c() {
        XQ xq;
        ImageView imageView = (ImageView) this.Q;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC4596h30.a(drawable);
        }
        if (drawable == null || (xq = (XQ) this.R) == null) {
            return;
        }
        C5829lf.c(drawable, xq, imageView.getDrawableState());
    }

    public C0570Fm d() {
        String str = ((Long) this.Q) == null ? " tokenExpirationTimestamp" : "";
        if (str.isEmpty()) {
            return new C0570Fm(((Long) this.Q).longValue(), this.P, (String) this.R);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void e(int i) {
        if (i < 0 || i >= this.P) {
            StringBuilder sbH = AbstractC6079mb1.h("Index ", i, ", size ");
            sbH.append(this.P);
            throw new IndexOutOfBoundsException(sbH.toString());
        }
    }

    public C0679Gn0 f() {
        int i;
        int i2;
        int i3;
        C8791wi c8791wi = (C8791wi) this.Q;
        int i4 = 0;
        if ((c8791wi instanceof Collection) && c8791wi.isEmpty()) {
            i = 0;
        } else {
            Iterator<E> it = c8791wi.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((EnumC0783Hn0) it.next()) == EnumC0783Hn0.ACCEPTED && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        if ((c8791wi instanceof Collection) && c8791wi.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<E> it2 = c8791wi.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((EnumC0783Hn0) it2.next()) == EnumC0783Hn0.TIE && (i2 = i2 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        if ((c8791wi instanceof Collection) && c8791wi.isEmpty()) {
            i3 = 0;
        } else {
            Iterator<E> it3 = c8791wi.iterator();
            i3 = 0;
            while (it3.hasNext()) {
                if (((EnumC0783Hn0) it3.next()) == EnumC0783Hn0.NEAR && (i3 = i3 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        if (!(c8791wi instanceof Collection) || !c8791wi.isEmpty()) {
            Iterator<E> it4 = c8791wi.iterator();
            while (it4.hasNext()) {
                if (((EnumC0783Hn0) it4.next()) == EnumC0783Hn0.LOW && (i4 = i4 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return new C0679Gn0(i, i2, i3, i4);
    }

    @Override // defpackage.TJ0
    public Object getKey(int i) {
        int i2 = i - this.P;
        if (i2 >= 0) {
            Object[] objArr = (Object[]) this.R;
            if (i2 <= objArr.length - 1) {
                return objArr[i2];
            }
        }
        return null;
    }

    public void h(C7613sJ1 c7613sJ1) {
        List list = c7613sJ1.a;
        int size = list.size();
        int i = 0;
        while (true) {
            DJ1 dj1 = (DJ1) this.R;
            if (i >= size) {
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.Q;
                if (interfaceC7876tI0 == null) {
                    throw new IllegalStateException("layoutCoordinates not set".toString());
                }
                AbstractC8765wc3.e(c7613sJ1, interfaceC7876tI0.T(0L), new C5891lt1(7, this, dj1), false);
                if (this.P == 2) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((C9489zJ1) list.get(i2)).a();
                    }
                    C7416rb c7416rb = c7613sJ1.b;
                    if (c7416rb == null) {
                        return;
                    }
                    c7416rb.P = !dj1.d;
                    return;
                }
                return;
            }
            if (((C9489zJ1) list.get(i)).b()) {
                if (this.P == 2) {
                    InterfaceC7876tI0 interfaceC7876tI1 = (InterfaceC7876tI0) this.Q;
                    if (interfaceC7876tI1 == null) {
                        throw new IllegalStateException("layoutCoordinates not set".toString());
                    }
                    AbstractC8765wc3.e(c7613sJ1, interfaceC7876tI1.T(0L), new C8006tm1(dj1, 11), true);
                }
                this.P = 3;
                return;
            }
            i++;
        }
    }

    public C9192yC0 i(int i) {
        e(i);
        C9192yC0 c9192yC0 = (C9192yC0) this.R;
        if (c9192yC0 != null) {
            int i2 = c9192yC0.b;
            int i3 = c9192yC0.a;
            if (i < i2 + i3 && i3 <= i) {
                return c9192yC0;
            }
        }
        C8266uk1 c8266uk1 = (C8266uk1) this.Q;
        C9192yC0 c9192yC1 = (C9192yC0) c8266uk1.O[Nf3.a(i, c8266uk1)];
        this.R = c9192yC1;
        return c9192yC1;
    }

    public String j(EnumC2427Xi1 enumC2427Xi1, String str) {
        EnumC2427Xi1 enumC2427Xi2 = EnumC2427Xi1.FAST;
        if (enumC2427Xi1 != enumC2427Xi2 || ((String) this.R).length() > 0 || l() != enumC2427Xi2) {
            return null;
        }
        this.R = str;
        return str;
    }

    public void k(int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.Q;
        Context context = imageView.getContext();
        int[] iArr = JN1.e;
        C2231Vl1 c2231Vl1R = C2231Vl1.r(context, null, iArr, i, 0);
        EL2.c(imageView, imageView.getContext(), iArr, null, (TypedArray) c2231Vl1R.Q, i);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) c2231Vl1R.Q;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = Va3.c(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC4596h30.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                AbstractC8057tz0.c(imageView, c2231Vl1R.j(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC8057tz0.d(imageView, AbstractC4596h30.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            c2231Vl1R.v();
        }
    }

    public EnumC2427Xi1 l() {
        EnumC2427Xi1 enumC2427Xi1 = AbstractC2531Yi1.a;
        C4423gP0 c4423gP0 = AbstractC4691hP0.a;
        XO0 xo0 = AbstractC4691hP0.a.e;
        EnumC2427Xi1 enumC2427Xi2 = (AbstractC2531Yi1.a != EnumC2427Xi1.FAST || xo0 == null || xo0 == XO0.FAST) ? AbstractC2531Yi1.a : EnumC2427Xi1.EXPRESSIVE;
        if (enumC2427Xi2 != ((EnumC2427Xi1) this.Q)) {
            this.Q = enumC2427Xi2;
            this.R = "";
            this.P = 0;
        }
        EnumC2427Xi1 enumC2427Xi3 = EnumC2427Xi1.FAST;
        return (enumC2427Xi2 == enumC2427Xi3 && ((String) this.R).length() == 0) ? enumC2427Xi3 : EnumC2427Xi1.EXPRESSIVE;
    }

    public void m(C7715sh0 c7715sh0) {
        Cursor cursorO = c7715sh0.O("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = cursorO.moveToFirst() && cursorO.getInt(0) == 0;
            AbstractC8254uh3.a(cursorO, null);
            C2659Zo1 c2659Zo1 = (C2659Zo1) this.R;
            c2659Zo1.getClass();
            C2659Zo1.i(c7715sh0);
            if (!z) {
                C3449cl0 c3449cl0S = C2659Zo1.s(c7715sh0);
                if (!c3449cl0S.b) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + c3449cl0S.a);
                }
            }
            c7715sh0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            c7715sh0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c2659Zo1.P;
            List list = workDatabase_Impl.f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C3591dI) workDatabase_Impl.f.get(i)).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(cursorO, th);
                throw th2;
            }
        }
    }

    public void n(C7715sh0 c7715sh0, int i, int i2) {
        p(c7715sh0, i, i2);
    }

    public void o(C7715sh0 c7715sh0) {
        Cursor cursorO = c7715sh0.O("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = cursorO.moveToFirst() && cursorO.getInt(0) != 0;
            AbstractC8254uh3.a(cursorO, null);
            if (z) {
                Cursor cursorH = c7715sh0.H(new C7957tc("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorH.moveToFirst() ? cursorH.getString(0) : null;
                    AbstractC8254uh3.a(cursorH, null);
                    if (!"7d73d21f1bd82c9e5268b6dcf9fde2cb".equals(string) && !"3071c8717539de5d5353f4c8cd59a032".equals(string)) {
                        throw new IllegalStateException(AbstractC1329Mu.h("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 7d73d21f1bd82c9e5268b6dcf9fde2cb, found: ", string));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(cursorH, th);
                        throw th2;
                    }
                }
            } else {
                ((C2659Zo1) this.R).getClass();
                C3449cl0 c3449cl0S = C2659Zo1.s(c7715sh0);
                if (!c3449cl0S.b) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + c3449cl0S.a);
                }
                c7715sh0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c7715sh0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
            }
            C2659Zo1 c2659Zo1 = (C2659Zo1) this.R;
            ((WorkDatabase_Impl) c2659Zo1.P).a = c7715sh0;
            c7715sh0.w("PRAGMA foreign_keys = ON");
            DD0 dd0 = ((WorkDatabase_Impl) c2659Zo1.P).d;
            synchronized (dd0.k) {
                if (!dd0.f) {
                    c7715sh0.w("PRAGMA temp_store = MEMORY;");
                    c7715sh0.w("PRAGMA recursive_triggers='ON';");
                    c7715sh0.w("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                    dd0.c(c7715sh0);
                    dd0.g = c7715sh0.g("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                    dd0.f = true;
                }
            }
            List list = ((WorkDatabase_Impl) c2659Zo1.P).f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C3591dI c3591dI = (C3591dI) ((WorkDatabase_Impl) c2659Zo1.P).f.get(i);
                    c3591dI.getClass();
                    c7715sh0.c();
                    try {
                        StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                        c3591dI.a.getClass();
                        sb.append(System.currentTimeMillis() - WV2.a);
                        sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                        c7715sh0.w(sb.toString());
                        c7715sh0.Q();
                        c7715sh0.m();
                    } catch (Throwable th3) {
                        c7715sh0.m();
                        throw th3;
                    }
                }
            }
            this.Q = null;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC8254uh3.a(cursorO, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:90:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:3: B:11:0x002a->B:96:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0069 A[SYNTHETIC] */
    public void p(C7715sh0 c7715sh0, int i, int i2) {
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z;
        Integer num;
        int i3;
        int iIntValue;
        int iIntValue2;
        QW qw = (QW) this.Q;
        C2659Zo1 c2659Zo1 = (C2659Zo1) this.R;
        if (qw != null) {
            C5050ik c5050ik = qw.d;
            c5050ik.getClass();
            if (i == i2) {
                iterable = Q50.O;
            } else {
                boolean z2 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i;
                while (true) {
                    if (z2) {
                        if (iIntValue3 < i2) {
                            treeMap = (TreeMap) c5050ik.a.get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z2) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (z2) {
                                        i3 = iIntValue3 + 1;
                                        iIntValue = num.intValue();
                                        if (i3 <= iIntValue && iIntValue <= i2) {
                                            arrayList.add(treeMap.get(num));
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        iIntValue2 = num.intValue();
                                        if (i2 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            arrayList.add(treeMap.get(num));
                                            iIntValue3 = num.intValue();
                                            z = true;
                                            break;
                                            break;
                                        }
                                    }
                                }
                                if (!z) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i2) {
                        treeMap = (TreeMap) c5050ik.a.get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z2) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (z2) {
                                    i3 = iIntValue3 + 1;
                                    iIntValue = num.intValue();
                                    if (i3 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    iIntValue2 = num.intValue();
                                    if (i2 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                c2659Zo1.getClass();
                C3348cO0 c3348cO0 = new C3348cO0();
                Cursor cursorO = c7715sh0.O("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (cursorO.moveToNext()) {
                    try {
                        c3348cO0.add(cursorO.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(cursorO, th);
                            throw th2;
                        }
                    }
                }
                AbstractC8254uh3.a(cursorO, null);
                ListIterator listIterator = AbstractC6820pM.c(c3348cO0).listIterator(0);
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        break;
                    }
                    String str = (String) c2042Tq0.next();
                    if (AbstractC8011tn2.u(str, "room_fts_content_sync_", false)) {
                        c7715sh0.w("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((AbstractC7979tg1) it2.next()).a(c7715sh0);
                }
                C3449cl0 c3449cl0S = C2659Zo1.s(c7715sh0);
                if (!c3449cl0S.b) {
                    throw new IllegalStateException("Migration didn't properly handle: " + c3449cl0S.a);
                }
                c7715sh0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c7715sh0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                return;
            }
        }
        QW qw2 = (QW) this.Q;
        if (qw2 == null || qw2.a(i, i2)) {
            throw new IllegalStateException(AbstractC1329Mu.e(i, i2, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
        }
        c2659Zo1.getClass();
        c7715sh0.w("DROP TABLE IF EXISTS `Dependency`");
        c7715sh0.w("DROP TABLE IF EXISTS `WorkSpec`");
        c7715sh0.w("DROP TABLE IF EXISTS `WorkTag`");
        c7715sh0.w("DROP TABLE IF EXISTS `SystemIdInfo`");
        c7715sh0.w("DROP TABLE IF EXISTS `WorkName`");
        c7715sh0.w("DROP TABLE IF EXISTS `WorkProgress`");
        c7715sh0.w("DROP TABLE IF EXISTS `Preference`");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c2659Zo1.P;
        List list = workDatabase_Impl.f;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((C3591dI) workDatabase_Impl.f.get(i4)).getClass();
            }
        }
        C2659Zo1.i(c7715sh0);
    }

    public boolean q(C7665sW1 c7665sW1) {
        String str = c7665sW1.a;
        if (str.length() == 0 || ((LinkedHashSet) this.R).contains(str)) {
            return false;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.Q;
        C7665sW1 c7665sW2 = (C7665sW1) linkedHashMap.get(str);
        if (c7665sW2 != null && c7665sW1.d.length() == 0) {
            c7665sW1 = C7665sW1.a(c7665sW1, null, c7665sW2.d, 7);
        }
        linkedHashMap.put(str, c7665sW1);
        while (linkedHashMap.size() > this.P) {
            linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
        }
        return true;
    }

    public void r(String str, C7958tc0 c7958tc0) {
        int i = this.P + 1;
        Object[] objArr = (Object[]) this.Q;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = iHighestOneBit + iHighestOneBit;
            }
            if (i3 < 0) {
                i3 = Reader.READ_DONE;
            }
            this.Q = Arrays.copyOf(objArr, i3);
        }
        Object[] objArr2 = (Object[]) this.Q;
        int i4 = this.P;
        int i5 = i4 + i4;
        objArr2[i5] = str;
        objArr2[i5 + 1] = c7958tc0;
        this.P = i4 + 1;
    }

    public byte[] s(int i) {
        ((Fb3) this.R).h = Boolean.valueOf(1 == (i ^ 1));
        Fb3 fb3 = (Fb3) this.R;
        fb3.f = Boolean.FALSE;
        Zh3 zh3 = new Zh3(fb3);
        C4561gv1 c4561gv1 = (C4561gv1) this.Q;
        c4561gv1.a = zh3;
        try {
            Ki3.a0();
            Ki3 ki3 = Ki3.i0;
            if (i != 0) {
                Wf3 wf3 = new Wf3(c4561gv1);
                C7398rW2 c7398rW2 = new C7398rW2(5);
                ki3.p(c7398rW2);
                return new DM1(new HashMap((HashMap) c7398rW2.P), new HashMap((HashMap) c7398rW2.Q), (TZ2) c7398rW2.R).c(wf3);
            }
            Wf3 wf4 = new Wf3(c4561gv1);
            AE0 ae0 = new AE0();
            ki3.p(ae0);
            ae0.R = true;
            StringWriter stringWriter = new StringWriter();
            try {
                NE0 ne0 = new NE0(stringWriter, ae0.O, ae0.P, ae0.Q, ae0.R);
                ne0.f(wf4);
                ne0.h();
                ne0.b.flush();
            } catch (IOException unused) {
            }
            return stringWriter.toString().getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    public String toString() {
        switch (this.O) {
            case 12:
                StringBuilder sb = new StringBuilder();
                if (((FM1) this.Q) == FM1.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.P);
                sb.append(' ');
                sb.append((String) this.R);
                return sb.toString();
            case TYPE_UINT32_VALUE:
                C0584Fp1 c0584Fp1 = (C0584Fp1) this.Q;
                int i = c0584Fp1.b;
                long j = c0584Fp1.c;
                StringBuilder sb2 = new StringBuilder("WireOffer(v");
                AbstractC0094Ax.x(sb2, this.P, ", files=", i, ", bytes=");
                return AbstractC3708dj.i(j, ")", sb2);
            default:
                return super.toString();
        }
    }

    public C0991Jn0(DJ1 dj1) {
        this.O = 7;
        this.R = dj1;
        this.P = 1;
    }

    public C0991Jn0(C4561gv1 c4561gv1, int i) {
        this.O = 17;
        this.R = new Fb3();
        this.Q = c4561gv1;
        Ki3.a0();
        this.P = i;
    }

    public C0991Jn0(FM1 fm1, int i, String str) {
        this.O = 12;
        this.Q = fm1;
        this.P = i;
        this.R = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0991Jn0(QW qw, C2659Zo1 c2659Zo1) {
        this(20, 9);
        this.O = 9;
        this.Q = qw;
        this.R = c2659Zo1;
    }

    public C0991Jn0(ImageView imageView) {
        this.O = 1;
        this.P = 0;
        this.Q = imageView;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    public C0991Jn0(ZB0 zb0, AbstractC4773hh3 abstractC4773hh3) {
        Object c8739wX;
        this.O = 6;
        C0991Jn0 c0991Jn0C = abstractC4773hh3.c();
        int i = zb0.O;
        if (i >= 0) {
            int iMin = Math.min(zb0.P, c0991Jn0C.P - 1);
            if (iMin < i) {
                this.Q = AbstractC9090xp1.a;
                this.R = new Object[0];
                this.P = 0;
                return;
            }
            int i2 = (iMin - i) + 1;
            this.R = new Object[i2];
            this.P = i;
            C2431Xj1 c2431Xj1 = new C2431Xj1(i2);
            c0991Jn0C.e(i);
            c0991Jn0C.e(iMin);
            if (iMin >= i) {
                C8266uk1 c8266uk1 = (C8266uk1) c0991Jn0C.Q;
                int iA = Nf3.a(i, c8266uk1);
                int i3 = ((C9192yC0) c8266uk1.O[iA]).a;
                while (i3 <= iMin) {
                    C9192yC0 c9192yC0 = (C9192yC0) c8266uk1.O[iA];
                    InterfaceC0139Bi0 key = ((MJ0) c9192yC0.c).getKey();
                    int i4 = c9192yC0.a;
                    int iMax = Math.max(i, i4);
                    int iMin2 = Math.min(iMin, (c9192yC0.b + i4) - 1);
                    if (iMax <= iMin2) {
                        while (true) {
                            if (key != null) {
                                c8739wX = key.k(Integer.valueOf(iMax - i4));
                                c8739wX = c8739wX == null ? new C8739wX(iMax) : c8739wX;
                            }
                            c2431Xj1.f(iMax, c8739wX);
                            ((Object[]) this.R)[iMax - this.P] = c8739wX;
                            iMax = iMax != iMin2 ? iMax + 1 : iMax;
                        }
                    }
                    i3 += c9192yC0.b;
                    iA++;
                }
                this.Q = c2431Xj1;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first".toString());
    }

    public C0991Jn0(Collection collection) {
        Integer num;
        this.O = 14;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (true ^ AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSetO0 = AbstractC6552oM.o0(arrayList);
        this.Q = hashSetO0;
        HashSet hashSet = new HashSet();
        Iterator it = hashSetO0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            int length = str.length();
            if (1 <= length) {
                int i = 1;
                while (true) {
                    hashSet.add(str.substring(0, i));
                    i = i != length ? i + 1 : i;
                }
            }
        }
        this.R = hashSet;
        Iterator it2 = ((HashSet) this.Q).iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(((String) it2.next()).length());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((String) it2.next()).length());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        this.P = num != null ? num.intValue() : 0;
    }

    public C0991Jn0(int i, byte[] bArr, C0584Fp1 c0584Fp1) {
        this.O = 13;
        this.P = i;
        this.Q = c0584Fp1;
        this.R = Arrays.copyOf(bArr, bArr.length);
    }

    public C0991Jn0(int i, String str, ArrayList arrayList) {
        this.O = 8;
        this.R = str;
        this.P = i;
        this.Q = arrayList;
    }

    public C0991Jn0(int i, byte b) {
        EnumC2427Xi1 enumC2427Xi1;
        this.O = i;
        switch (i) {
            case 5:
                this.Q = new C8266uk1(new C9192yC0[16]);
                break;
            case 10:
                this.P = 32;
                this.Q = new LinkedHashMap();
                this.R = new LinkedHashSet();
                break;
            case 16:
                this.Q = new Object[8];
                this.P = 0;
                break;
            default:
                EnumC2427Xi1 enumC2427Xi2 = AbstractC2531Yi1.a;
                C4423gP0 c4423gP0 = AbstractC4691hP0.a;
                XO0 xo0 = AbstractC4691hP0.a.e;
                if (AbstractC2531Yi1.a == EnumC2427Xi1.FAST && xo0 != null && xo0 != XO0.FAST) {
                    enumC2427Xi1 = EnumC2427Xi1.EXPRESSIVE;
                } else {
                    enumC2427Xi1 = AbstractC2531Yi1.a;
                }
                this.Q = enumC2427Xi1;
                this.R = "";
                break;
        }
    }

    public C0991Jn0(int i, int i2) {
        this.O = i2;
        switch (i2) {
            case 9:
                this.P = i;
                break;
            default:
                this.P = i;
                this.Q = new C8791wi();
                this.R = "";
                break;
        }
    }

    public C0991Jn0(int i, String str, EnumC4185fW2 enumC4185fW2) {
        this.O = 15;
        this.P = i;
        this.R = str;
        this.Q = enumC4185fW2;
    }

    public C0991Jn0(JL2 jl2) {
        this.O = 3;
        this.Q = jl2;
    }
}
