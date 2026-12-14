package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ae0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2881ae0 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;

    public C2881ae0(int i, boolean z) {
        switch (i) {
            case 4:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                break;
            default:
                this.b = new Object();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.a = true;
                break;
        }
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(AbstractC1178Li.a);
        arrayList2.add(AbstractC1178Li.c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                } while (!AbstractC1178Li.a(size, (Rational) it2.next(), AbstractC2504Yb2.c));
            }
        }
        return arrayList2;
    }

    public static HashMap f(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = d(arrayList).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (AbstractC1178Li.a(size, rational, AbstractC2504Yb2.c)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static void k(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void l(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public String a() {
        StringBuilder sb;
        C8390vC2 c8390vC2;
        int iQ;
        boolean z = true;
        StringBuilder sb2 = new StringBuilder();
        loop0: while (true) {
            int i = 0;
            while (true) {
                Set set = C8658wC2.a;
                while (true) {
                    sb = (StringBuilder) this.d;
                    c8390vC2 = null;
                    if (i >= sb.length()) {
                        break;
                    }
                    char cCharAt = sb.charAt(i);
                    if (cCharAt == '\n') {
                        c8390vC2 = new C8390vC2(C8658wC2.c(i + 1, sb), true);
                        break;
                    }
                    if (AbstractC5868ln2.y(".!?।…", cCharAt)) {
                        while (true) {
                            i++;
                            if (i >= sb.length() || (!AbstractC5868ln2.y(".!?।…", sb.charAt(i)) && !AbstractC5868ln2.y("\"')]*”’", sb.charAt(i)))) {
                                break;
                            }
                        }
                        if (i >= sb.length()) {
                            break;
                        }
                        if (Qg3.j(sb.charAt(i))) {
                            c8390vC2 = new C8390vC2(C8658wC2.c(i, sb), true);
                            break;
                        }
                    } else {
                        if (AbstractC5868ln2.y(",;:—–", cCharAt)) {
                            if (cCharAt != 8212 && cCharAt != 8211) {
                                int i2 = i + 1;
                                if (i2 >= sb.length()) {
                                    break;
                                }
                                if (Qg3.j(sb.charAt(i2))) {
                                    c8390vC2 = new C8390vC2(C8658wC2.c(i2, sb), false);
                                    break;
                                }
                            } else {
                                c8390vC2 = new C8390vC2(C8658wC2.c(i + 1, sb), false);
                                break;
                            }
                        }
                        i++;
                    }
                }
                if (c8390vC2 != null) {
                    i = c8390vC2.a;
                    String strSubstring = sb.substring(0, i);
                    if (c8390vC2.b) {
                        sb2.append(i(strSubstring, this.a));
                        this.a = false;
                        break;
                    }
                    if (this.a || C8658wC2.a(strSubstring)) {
                        sb2.append(i(strSubstring, true));
                        this.a = true;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
            sb.delete(0, i);
        }
        if (sb.length() > 320 && (iQ = AbstractC5868ln2.Q(sb, new char[]{' ', '\t'}, AbstractC5868ln2.G(sb), false)) > 0) {
            int i3 = iQ + 1;
            String strSubstring2 = sb.substring(0, i3);
            sb2.append(i(strSubstring2, this.a));
            if (!this.a && !C8658wC2.a(strSubstring2)) {
                z = false;
            }
            this.a = z;
            sb.delete(0, i3);
        }
        return sb2.toString();
    }

    public String b() {
        StringBuilder sb = (StringBuilder) this.d;
        try {
            String string = sb.toString();
            sb.setLength(0);
            boolean z = this.a;
            this.a = false;
            return AbstractC8011tn2.o(string) ? string : i(string, z);
        } catch (Exception e) {
            Set set = BC2.a;
            BC2.f(e);
            String string2 = sb.toString();
            sb.setLength(0);
            this.a = false;
            return string2;
        }
    }

    public ArrayList c(QI2 qi2) {
        Size[] sizeArr;
        int iO = qi2.o();
        List list = (List) ((InterfaceC0199Bx0) qi2).d(InterfaceC0199Bx0.t, null);
        if (list == null) {
            sizeArr = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).intValue() == iO) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List listAsList = sizeArr != null ? Arrays.asList(sizeArr) : null;
        if (listAsList == null) {
            listAsList = ((InterfaceC1449Ny) this.b).m(iO);
        }
        ArrayList arrayList = new ArrayList(listAsList);
        Collections.sort(arrayList, new C3611dN(true));
        arrayList.isEmpty();
        return arrayList;
    }

    public int[] e() {
        synchronized (this) {
            try {
                if (!this.a) {
                    return null;
                }
                long[] jArr = (long[]) this.b;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    int i4 = 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.c;
                    if (z != zArr[i2]) {
                        int[] iArr = (int[]) this.d;
                        if (!z) {
                            i4 = 2;
                        }
                        iArr[i2] = i4;
                    } else {
                        ((int[]) this.d)[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.a = false;
                return (int[]) ((int[]) this.d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void g() {
        try {
            if (this.a) {
                return;
            }
            Boolean boolJ = j();
            this.c = boolJ;
            if (boolJ == null) {
                ((B70) ((InterfaceC6408no2) this.b)).a(new C2485Xx());
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean h() {
        boolean z;
        boolean zBooleanValue;
        try {
            g();
            Boolean bool = (Boolean) this.c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                C1678Qd0 c1678Qd0 = ((FirebaseMessaging) this.d).a;
                c1678Qd0.a();
                C4718hW c4718hW = (C4718hW) c1678Qd0.g.get();
                synchronized (c4718hW) {
                    z = c4718hW.a;
                }
                zBooleanValue = z;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:158:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[LOOP:8: B:110:0x01c8->B:188:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x014e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0176  */
    /* JADX WARN: Code duplicated, block: B:92:0x017f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0195  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String i(String str, boolean z) {
        int size;
        int i;
        int i2;
        Iterator it;
        int size2;
        int i3;
        int iMin;
        List list;
        Iterable iterableE;
        YB0 it2;
        int iA;
        String str2;
        int i4;
        int iHashCode;
        Set set = C8658wC2.a;
        ArrayList arrayListD = C8658wC2.d(str);
        String str3 = null;
        if (!arrayListD.isEmpty()) {
            Iterator it3 = arrayListD.iterator();
            while (true) {
                boolean zHasNext = it3.hasNext();
                C9431z6 c9431z6 = (C9431z6) this.b;
                if (!zHasNext) {
                    int size3 = arrayListD.size() - 1;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size3) {
                            if (!c9431z6.a) {
                                break;
                            }
                            int size4 = arrayListD.size() - 1;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size4) {
                                    if (z || !C8658wC2.b(str, arrayListD)) {
                                        break;
                                        break;
                                    }
                                    if (arrayListD.isEmpty()) {
                                        size = arrayListD.size();
                                        i = 0;
                                        while (true) {
                                            if (i < size) {
                                                str2 = (String) arrayListD.get(i);
                                                i4 = i + 1;
                                                String str4 = (String) AbstractC6552oM.L(i4, arrayListD);
                                                String str5 = (String) AbstractC6552oM.L(i + 2, arrayListD);
                                                iHashCode = str2.hashCode();
                                                Set set2 = C8658wC2.e;
                                                Set set3 = C8658wC2.d;
                                                switch (iHashCode) {
                                                    case -1383261863:
                                                        if (!str2.equals("boss's")) {
                                                            i = i4;
                                                        }
                                                        break;
                                                    case -836031945:
                                                        if (!str2.equals("user's")) {
                                                            i = i4;
                                                        }
                                                        break;
                                                    case 3325:
                                                        if (str2.equals("he") || ((!AbstractC6552oM.B(set3, str4) || AbstractC2894ag3.b(str4, "is")) && (!AbstractC2894ag3.b(str4, "is") || !AbstractC6552oM.B(set2, str5)))) {
                                                            i = i4;
                                                        }
                                                        break;
                                                    case 3029869:
                                                        if (str2.equals("boss") || !AbstractC6552oM.B(set3, str4)) {
                                                            i = i4;
                                                        }
                                                        break;
                                                    case 3196649:
                                                        if (str2.equals("he's") || !AbstractC6552oM.B(set2, str4)) {
                                                            i = i4;
                                                        }
                                                        break;
                                                    case 3599307:
                                                        if (str2.equals("user") || (!AbstractC2894ag3.b(AbstractC6552oM.L(i - 1, arrayListD), "the") && !AbstractC6552oM.B(set3, str4))) {
                                                            i = i4;
                                                        }
                                                        break;
                                                    default:
                                                        continue;
                                                        continue;
                                                        i = i4;
                                                        break;
                                                }
                                                str3 = "third";
                                            } else {
                                                for (i2 = 0; i2 < arrayListD.size(); i2++) {
                                                    it = C8658wC2.f.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            list = (List) it.next();
                                                            if (list.size() + i2 <= arrayListD.size()) {
                                                                iterableE = AbstractC6820pM.e(list);
                                                                if ((iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                                                                    it2 = iterableE.iterator();
                                                                    while (true) {
                                                                        if (it2.Q) {
                                                                            iA = it2.a();
                                                                            if (!AbstractC2894ag3.b(arrayListD.get(i2 + iA), list.get(iA))) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                size2 = list.size();
                                                            }
                                                        } else {
                                                            size2 = 0;
                                                        }
                                                    }
                                                    if (size2 > 0) {
                                                        i3 = size2 + i2;
                                                        iMin = Math.min(arrayListD.size(), i3 + 3);
                                                        while (true) {
                                                            if (i3 >= iMin) {
                                                                continue;
                                                            } else if (C8658wC2.g.contains(arrayListD.get(i3)) || AbstractC6552oM.B(C8658wC2.h, AbstractC6552oM.L(i3 + 1, arrayListD))) {
                                                                i3++;
                                                            } else {
                                                                str3 = "plan";
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        Iterator it4 = arrayListD.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (C8658wC2.c.contains((String) it4.next())) {
                                                    str3 = "work";
                                                    break;
                                                }
                                            } else {
                                                size = arrayListD.size();
                                                i = 0;
                                                while (true) {
                                                    if (i < size) {
                                                        str2 = (String) arrayListD.get(i);
                                                        i4 = i + 1;
                                                        String str6 = (String) AbstractC6552oM.L(i4, arrayListD);
                                                        String str7 = (String) AbstractC6552oM.L(i + 2, arrayListD);
                                                        iHashCode = str2.hashCode();
                                                        Set set4 = C8658wC2.e;
                                                        Set set5 = C8658wC2.d;
                                                        switch (iHashCode) {
                                                            case -1383261863:
                                                                if (!str2.equals("boss's")) {
                                                                    i = i4;
                                                                }
                                                                break;
                                                            case -836031945:
                                                                if (!str2.equals("user's")) {
                                                                    i = i4;
                                                                }
                                                                break;
                                                            case 3325:
                                                                if (str2.equals("he")) {
                                                                    continue;
                                                                }
                                                                i = i4;
                                                                break;
                                                            case 3029869:
                                                                if (str2.equals("boss")) {
                                                                    continue;
                                                                }
                                                                i = i4;
                                                                break;
                                                            case 3196649:
                                                                if (str2.equals("he's")) {
                                                                    continue;
                                                                }
                                                                i = i4;
                                                                break;
                                                            case 3599307:
                                                                if (str2.equals("user")) {
                                                                    continue;
                                                                }
                                                                i = i4;
                                                                break;
                                                            default:
                                                                continue;
                                                                continue;
                                                                i = i4;
                                                                break;
                                                        }
                                                        str3 = "third";
                                                    } else {
                                                        while (i2 < arrayListD.size()) {
                                                            it = C8658wC2.f.iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    list = (List) it.next();
                                                                    if (list.size() + i2 <= arrayListD.size()) {
                                                                        iterableE = AbstractC6820pM.e(list);
                                                                        if (iterableE instanceof Collection) {
                                                                            it2 = iterableE.iterator();
                                                                            while (true) {
                                                                                if (it2.Q) {
                                                                                    iA = it2.a();
                                                                                    if (!AbstractC2894ag3.b(arrayListD.get(i2 + iA), list.get(iA))) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            it2 = iterableE.iterator();
                                                                            while (true) {
                                                                                if (it2.Q) {
                                                                                    iA = it2.a();
                                                                                    if (!AbstractC2894ag3.b(arrayListD.get(i2 + iA), list.get(iA))) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        size2 = list.size();
                                                                    }
                                                                } else {
                                                                    size2 = 0;
                                                                }
                                                            }
                                                            if (size2 > 0) {
                                                                i3 = size2 + i2;
                                                                iMin = Math.min(arrayListD.size(), i3 + 3);
                                                                while (true) {
                                                                    if (i3 >= iMin) {
                                                                        if (C8658wC2.g.contains(arrayListD.get(i3))) {
                                                                        }
                                                                        i3++;
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (AbstractC2894ag3.b(arrayListD.get(i6), "tool") || AbstractC2894ag3.b(arrayListD.get(i6), "function")) {
                                        if (C8658wC2.b.contains(arrayListD.get(i6 + 1))) {
                                        }
                                    }
                                    i6++;
                                }
                            }
                        } else {
                            int i7 = i5 + 1;
                            if (!AbstractC2894ag3.b(arrayListD.get(i7), "brief") || (!AbstractC2894ag3.b(arrayListD.get(i5), "goodbye") && !AbstractC2894ag3.b(arrayListD.get(i5), "bye"))) {
                                i5 = i7;
                            }
                        }
                        str3 = "brief";
                        break;
                    }
                }
                String str8 = (String) it3.next();
                if (AbstractC5868ln2.y(str8, '_') && (C8658wC2.a.contains(str8) || ((HashSet) ((C0991Jn0) c9431z6.b).Q).contains(str8))) {
                    str3 = "tool";
                    break;
                }
            }
        }
        if (str3 == null) {
            return str;
        }
        try {
            ((InterfaceC0139Bi0) this.c).k(str3);
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public Boolean j() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        C1678Qd0 c1678Qd0 = ((FirebaseMessaging) this.d).a;
        c1678Qd0.a();
        Context context = c1678Qd0.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public void m(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            try {
                if (this.a) {
                    ((ArrayDeque) this.c).add(new Vh3(runnable, executor));
                } else {
                    this.a = true;
                    o(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n() {
        synchronized (this.b) {
            try {
                if (((ArrayDeque) this.c).isEmpty()) {
                    this.a = false;
                    return;
                }
                Vh3 vh3 = (Vh3) ((ArrayDeque) this.c).remove();
                o(vh3.b, vh3.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(Runnable runnable, Executor executor) {
        try {
            executor.execute(new dj3(1, this, runnable));
        } catch (RejectedExecutionException unused) {
            n();
        }
    }

    public C2881ae0(InterfaceC1449Ny interfaceC1449Ny, Size size) {
        Rational rational;
        this.b = interfaceC1449Ny;
        interfaceC1449Ny.b();
        interfaceC1449Ny.c();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listM = interfaceC1449Ny.m(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
            if (listM.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listM, new C3611dN(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.c = rational;
        this.a = rational == null || rational.getNumerator() >= rational.getDenominator();
        this.d = new C8471vX(interfaceC1449Ny, rational);
    }

    public C2881ae0(int i) {
        this.b = new long[i];
        this.c = new boolean[i];
        this.d = new int[i];
    }

    public C2881ae0(FirebaseMessaging firebaseMessaging, InterfaceC6408no2 interfaceC6408no2) {
        this.d = firebaseMessaging;
        this.b = interfaceC6408no2;
    }

    public C2881ae0(C9431z6 c9431z6, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = c9431z6;
        this.c = interfaceC0139Bi0;
        this.d = new StringBuilder();
    }
}
