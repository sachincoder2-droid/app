package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: rE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7324rE0 implements InterfaceC0160Bn1, InterfaceC9205yF1, LL1, EN {
    public static boolean A(Context context) {
        Object nu1;
        try {
            if (((HashSet) C2555Yo1.a(context)).contains(context.getPackageName())) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            nu1 = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str == null) {
            str = "";
        }
        if (AbstractC8011tn2.o(str)) {
            return false;
        }
        ComponentName componentName = new ComponentName(context.getApplicationContext(), (Class<?>) MayaNotificationListener.class);
        List listD0 = AbstractC5868ln2.d0(str, new char[]{':'}, 0, 6);
        if (listD0.isEmpty()) {
            return false;
        }
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            String string = AbstractC5868ln2.s0((String) it.next()).toString();
            if (AbstractC8011tn2.n(string, componentName.flattenToString()) || AbstractC8011tn2.n(string, componentName.flattenToShortString()) || AbstractC5868ln2.l0(string, '/', string).equals(context.getPackageName())) {
                return true;
            }
        }
        return false;
    }

    public static boolean B(JSONObject jSONObject) {
        return AbstractC2894ag3.b(jSONObject.optString("error"), "update_required") || AbstractC5868ln2.x(jSONObject.optString("reason"), "purana version", true);
    }

    public static String C() {
        Object objPrevious;
        String string;
        String str;
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C8791wi c8791wi = MayaNotificationListener.U;
        synchronized (c8791wi) {
            try {
                ListIterator listIterator = c8791wi.listIterator(c8791wi.d());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (jCurrentTimeMillis - ((ST2) objPrevious).c > 1800000);
                ST2 st2 = (ST2) objPrevious;
                string = (st2 == null || (str = st2.a) == null) ? null : AbstractC5868ln2.s0(str).toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public static List D(int i, String str) {
        List listM0;
        C8791wi c8791wi = MayaNotificationListener.U;
        synchronized (c8791wi) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : c8791wi) {
                    if (AbstractC5868ln2.x(((ST2) obj).a, str, true)) {
                        arrayList.add(obj);
                    }
                }
                listM0 = AbstractC6552oM.m0(i, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM0;
    }

    public static void E(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return;
        }
        C8791wi c8791wi = MayaNotificationListener.W;
        synchronized (c8791wi) {
            c8791wi.h(new C5911ly1(string, Long.valueOf(System.currentTimeMillis())));
            while (true) {
                C8791wi c8791wi2 = MayaNotificationListener.W;
                if (c8791wi2.Q > 20) {
                    c8791wi2.o();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static EnumC2427Xi1 F(String str) {
        for (EnumC2427Xi1 enumC2427Xi1 : EnumC2427Xi1.values()) {
            if (AbstractC2894ag3.b(enumC2427Xi1.O, str)) {
                if (enumC2427Xi1 == null) {
                    return EnumC2427Xi1.S;
                }
                return enumC2427Xi1;
            }
        }
        enumC2427Xi1 = null;
        if (enumC2427Xi1 == null) {
            return EnumC2427Xi1.S;
        }
        return enumC2427Xi1;
    }

    public static String G(Context context, String str, String str2) {
        LinkedHashMap linkedHashMap = MayaNotificationListener.Y;
        synchronized (linkedHashMap) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            String strM = m(str);
            if (strM == null) {
                return null;
            }
            B91 b91 = (B91) linkedHashMap.get(strM);
            if (b91 == null) {
                return null;
            }
            RemoteInput[] remoteInputs = b91.a.getRemoteInputs();
            if (remoteInputs == null) {
                return null;
            }
            try {
                Intent intentAddFlags = new Intent().addFlags(268435456);
                Bundle bundle = new Bundle();
                for (RemoteInput remoteInput : remoteInputs) {
                    bundle.putCharSequence(remoteInput.getResultKey(), str2);
                }
                RemoteInput.addResultsToIntent(remoteInputs, intentAddFlags, bundle);
                b91.a.actionIntent.send(context, 0, intentAddFlags);
                E(str2);
                return strM;
            } catch (Exception unused) {
                LinkedHashMap linkedHashMap2 = MayaNotificationListener.Y;
                synchronized (linkedHashMap2) {
                    return null;
                }
            }
        }
    }

    public static String H(ST2 st2) {
        return st2.a + "\u0001" + st2.b + "\u0001" + st2.c;
    }

    public static String I(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        for (String str2 : AbstractC6820pM.i("You:", "Aap:")) {
            if (AbstractC8011tn2.u(string, str2, true)) {
                return AbstractC5868ln2.s0(AbstractC5868ln2.A(str2.length(), string)).toString();
            }
        }
        return string;
    }

    public static final O43 J(Object obj, Object obj2) {
        O43 o43B = (O43) obj;
        O43 o43 = (O43) obj2;
        if (!o43.isEmpty()) {
            if (!o43B.O) {
                o43B = o43B.b();
            }
            o43B.f();
            if (!o43.isEmpty()) {
                o43B.putAll(o43);
            }
        }
        return o43B;
    }

    public static final int i(int i) {
        return (i & 2) != 0 ? i | 64 : i;
    }

    public static final void j(ST2 st2) {
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        LinkedHashMap linkedHashMap = MayaNotificationListener.X;
        synchronized (linkedHashMap) {
            linkedHashMap.put(H(st2), Long.valueOf(st2.c));
            while (true) {
                LinkedHashMap linkedHashMap2 = MayaNotificationListener.X;
                if (linkedHashMap2.size() > 60) {
                    linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    public static final C2231Vl1 k(Bundle bundle) {
        Parcelable parcelable;
        Icon icon;
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        Parcelable parcelable2 = parcelableArray != null ? (Parcelable) AbstractC0450Ei.H(parcelableArray) : null;
        Bundle bundle2 = parcelable2 instanceof Bundle ? (Bundle) parcelable2 : null;
        if (bundle2 == null) {
            parcelable = null;
        } else {
            String string = bundle2.getString("type");
            if (string == null || !AbstractC8011tn2.u(string, "image/", false)) {
                bundle2 = null;
            }
            if (bundle2 != null) {
                parcelable = bundle2.getParcelable("uri");
            } else {
                parcelable = null;
            }
        }
        Uri uri = parcelable instanceof Uri ? (Uri) parcelable : null;
        Parcelable parcelable3 = bundle.getParcelable("android.picture");
        Bitmap bitmap = parcelable3 instanceof Bitmap ? (Bitmap) parcelable3 : null;
        if (Build.VERSION.SDK_INT >= 31) {
            Parcelable parcelable4 = bundle.getParcelable("android.pictureIcon");
            if (parcelable4 instanceof Icon) {
                icon = (Icon) parcelable4;
            } else {
                icon = null;
            }
        } else {
            icon = null;
        }
        if (uri == null && bitmap == null && icon == null) {
            return null;
        }
        return new C2231Vl1(uri, bitmap, icon, 9);
    }

    public static final boolean l(ST2 st2, long j) {
        boolean z;
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        LinkedHashMap linkedHashMap = MayaNotificationListener.X;
        synchronized (linkedHashMap) {
            z = linkedHashMap.remove(H(st2)) != null && j - st2.c < 60000;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003b  */
    public static String m(String str) {
        Object next;
        C5778lT1 c5778lT1;
        Object next2;
        Object next3;
        LQ1 lq1 = AbstractC6046mT1.a;
        Collection collectionValues = MayaNotificationListener.Y.values();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((B91) it.next()).b);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = AbstractC6046mT1.a(str);
        if (strA.length() == 0) {
            c5778lT1 = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                LQ1 lq2 = AbstractC6046mT1.a;
                if (!zHasNext) {
                    break;
                }
                Object next4 = it2.next();
                if (AbstractC6046mT1.a(((C5778lT1) next4).a).equals(strA)) {
                    arrayList2.add(next4);
                }
            }
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    long j = ((C5778lT1) next).d;
                    do {
                        Object next5 = it3.next();
                        long j2 = ((C5778lT1) next5).d;
                        if (j < j2) {
                            next = next5;
                            j = j2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            c5778lT1 = (C5778lT1) next;
            if (c5778lT1 == null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    String strA2 = AbstractC6046mT1.a(((C5778lT1) obj).b);
                    if (strA.length() != 0 && strA2.length() != 0) {
                        if (!strA.equals(strA2) && !AbstractC8011tn2.r(strA, " ", "", false).equals(AbstractC8011tn2.r(strA2, " ", "", false))) {
                            int i = 0;
                            while (true) {
                                if (i >= strA.length()) {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= strA2.length()) {
                                            StringBuilder sb = new StringBuilder();
                                            int length = strA.length();
                                            for (int i3 = 0; i3 < length; i3++) {
                                                char cCharAt = strA.charAt(i3);
                                                if (Character.isDigit(cCharAt)) {
                                                    sb.append(cCharAt);
                                                }
                                            }
                                            String string = sb.toString();
                                            StringBuilder sb2 = new StringBuilder();
                                            int length2 = strA2.length();
                                            for (int i4 = 0; i4 < length2; i4++) {
                                                char cCharAt2 = strA2.charAt(i4);
                                                if (Character.isDigit(cCharAt2)) {
                                                    sb2.append(cCharAt2);
                                                }
                                            }
                                            String string2 = sb2.toString();
                                            if (string.length() < 7 || string2.length() < 7 || !AbstractC5868ln2.q0(10, string).equals(AbstractC5868ln2.q0(10, string2))) {
                                                break;
                                            }
                                        } else {
                                            if (Character.isLetter(strA2.charAt(i2))) {
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } else {
                                    if (Character.isLetter(strA.charAt(i))) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                        }
                        arrayList3.add(obj);
                        break;
                    }
                }
                Iterator it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (it4.hasNext()) {
                        long j3 = ((C5778lT1) next2).d;
                        do {
                            Object next6 = it4.next();
                            long j4 = ((C5778lT1) next6).d;
                            if (j3 < j4) {
                                next2 = next6;
                                j3 = j4;
                            }
                        } while (it4.hasNext());
                    }
                } else {
                    next2 = null;
                }
                c5778lT1 = (C5778lT1) next2;
                if (c5778lT1 == null) {
                    if (strA.length() < 2) {
                        c5778lT1 = null;
                    } else {
                        List listD0 = AbstractC5868ln2.d0(strA, new char[]{' '}, 0, 6);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            C5778lT1 c5778lT2 = (C5778lT1) obj2;
                            if (!c5778lT2.c && jCurrentTimeMillis - c5778lT2.d <= 1800000 && AbstractC5868ln2.d0(AbstractC6046mT1.a(c5778lT2.b), new char[]{' '}, 0, 6).containsAll(listD0)) {
                                arrayList4.add(obj2);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(AbstractC6046mT1.a(((C5778lT1) it5.next()).b));
                        }
                        if (AbstractC6552oM.C(arrayList5).size() != 1) {
                            c5778lT1 = null;
                        } else {
                            Iterator it6 = arrayList4.iterator();
                            if (it6.hasNext()) {
                                next3 = it6.next();
                                if (it6.hasNext()) {
                                    long j5 = ((C5778lT1) next3).d;
                                    do {
                                        Object next7 = it6.next();
                                        long j6 = ((C5778lT1) next7).d;
                                        if (j5 < j6) {
                                            next3 = next7;
                                            j5 = j6;
                                        }
                                    } while (it6.hasNext());
                                }
                            } else {
                                next3 = null;
                            }
                            c5778lT1 = (C5778lT1) next3;
                        }
                    }
                }
            }
        }
        if (c5778lT1 != null) {
            return c5778lT1.a;
        }
        return null;
    }

    public static A91 n(InterfaceC0139Bi0 interfaceC0139Bi0) {
        StatusBarNotification[] activeNotifications;
        Notification notification;
        String packageName;
        CharSequence charSequence;
        String string;
        MayaNotificationListener mayaNotificationListener = MayaNotificationListener.Z;
        if (mayaNotificationListener != null) {
            if (!MayaNotificationListener.a0) {
                mayaNotificationListener = null;
            }
            if (mayaNotificationListener != null) {
                try {
                    activeNotifications = mayaNotificationListener.getActiveNotifications();
                } catch (Throwable unused) {
                    activeNotifications = null;
                }
                if (activeNotifications == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i = 0;
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (statusBarNotification != null) {
                        try {
                            notification = statusBarNotification.getNotification();
                        } catch (Throwable unused2) {
                        }
                    } else {
                        notification = null;
                    }
                    if (notification != null && AbstractC2894ag3.b(notification.category, "call") && (packageName = statusBarNotification.getPackageName()) != null && !packageName.equals(mayaNotificationListener.getPackageName())) {
                        if (((Boolean) interfaceC0139Bi0.k(packageName)).booleanValue()) {
                            i++;
                            Notification.Action[] actionArr = notification.actions;
                            if (actionArr != null) {
                                int length = actionArr.length;
                                for (int i2 = 0; i2 < length; i2++) {
                                    Notification.Action action = actionArr[i2];
                                    String string2 = (action == null || (charSequence = action.title) == null || (string = charSequence.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString();
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    if (string2.length() > 0) {
                                        arrayList.add(new C9448z91(string2, action.actionIntent));
                                    }
                                }
                            }
                        } else {
                            linkedHashSet.add(packageName);
                        }
                    }
                }
                return new A91(i, arrayList, AbstractC6552oM.q0(linkedHashSet));
            }
        }
        return null;
    }

    public static boolean o(String str) {
        Notification.Action action;
        RemoteInput[] remoteInputs;
        LinkedHashMap linkedHashMap = MayaNotificationListener.Y;
        synchronized (linkedHashMap) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            String strM = m(str);
            boolean z = false;
            if (strM == null) {
                return false;
            }
            B91 b91 = (B91) linkedHashMap.get(strM);
            if (b91 != null && (action = b91.a) != null && (remoteInputs = action.getRemoteInputs()) != null) {
                if (!(remoteInputs.length == 0)) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    public static Uri p(File file, C6956pr2 c6956pr2) throws Throwable {
        Uri uriInsert;
        int i;
        ContentValues contentValues;
        ContentResolver contentResolver = (ContentResolver) c6956pr2.P;
        Objects.requireNonNull(contentResolver);
        ContentValues contentValues2 = (ContentValues) c6956pr2.R;
        ContentValues contentValues3 = contentValues2 != null ? new ContentValues(contentValues2) : new ContentValues();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            contentValues3.put("is_pending", (Integer) 1);
        }
        try {
            try {
                uriInsert = contentResolver.insert((Uri) c6956pr2.Q, contentValues3);
                try {
                    if (uriInsert == null) {
                        throw new C0195Bw0(1, "Failed to insert a MediaStore URI.", null);
                    }
                    q(file, uriInsert, contentResolver);
                    if (i2 >= 29) {
                        ContentValues contentValues4 = new ContentValues();
                        if (i2 >= 29) {
                            contentValues4.put("is_pending", (Integer) 0);
                        }
                        contentResolver.update(uriInsert, contentValues4, null, null);
                    }
                    return uriInsert;
                } catch (IOException e) {
                    e = e;
                    throw new C0195Bw0(1, "Failed to write to MediaStore URI: " + uriInsert, e);
                } catch (SecurityException e2) {
                    e = e2;
                    throw new C0195Bw0(1, "Failed to write to MediaStore URI: " + uriInsert, e);
                }
            } catch (IOException e3) {
                e = e3;
                uriInsert = null;
                throw new C0195Bw0(1, "Failed to write to MediaStore URI: " + uriInsert, e);
            } catch (SecurityException e4) {
                e = e4;
                uriInsert = null;
                throw new C0195Bw0(1, "Failed to write to MediaStore URI: " + uriInsert, e);
            } catch (Throwable th) {
                th = th;
                c6956pr2 = 0;
                if (c6956pr2 != 0) {
                    contentValues = new ContentValues();
                    if (i >= 29) {
                        contentValues.put("is_pending", (Integer) 0);
                    }
                    contentResolver.update(c6956pr2, contentValues, null, null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (c6956pr2 != 0 && (i = Build.VERSION.SDK_INT) >= 29) {
                contentValues = new ContentValues();
                if (i >= 29) {
                    contentValues.put("is_pending", (Integer) 0);
                }
                contentResolver.update(c6956pr2, contentValues, null, null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void q(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream == null) {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        fileInputStream.close();
                        outputStreamOpenOutputStream.close();
                        return;
                    }
                    outputStreamOpenOutputStream.write(bArr, 0, i);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (outputStreamOpenOutputStream != null) {
                outputStreamOpenOutputStream.close();
            }
            throw th4;
        }
    }

    public static Typeface r(String str, C1794Rg0 c1794Rg0, int i) {
        if (C1378Ng0.a(i, 0) && AbstractC2894ag3.b(c1794Rg0, C1794Rg0.S) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iE = AbstractC3399ca3.e(i, c1794Rg0);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iE) : Typeface.create(str, iE);
    }

    public static C5778lT1 s(String str) {
        C5778lT1 c5778lT1;
        B91 b91;
        LinkedHashMap linkedHashMap = MayaNotificationListener.Y;
        synchronized (linkedHashMap) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            String strM = m(str);
            c5778lT1 = null;
            if (strM != null && (b91 = (B91) linkedHashMap.get(strM)) != null) {
                c5778lT1 = b91.b;
            }
        }
        return c5778lT1;
    }

    public static void t(Context context) {
        MayaNotificationListener mayaNotificationListener = MayaNotificationListener.Z;
        if (mayaNotificationListener != null) {
            if (!MayaNotificationListener.a0) {
                mayaNotificationListener = null;
            }
            if (mayaNotificationListener != null) {
                mayaNotificationListener.c();
                return;
            }
        }
        if (A(context)) {
            try {
                NotificationListenerService.requestRebind(new ComponentName(context.getApplicationContext(), (Class<?>) MayaNotificationListener.class));
            } catch (Throwable unused) {
            }
        }
    }

    public static String u(List list) {
        return list.isEmpty() ? "No recent WhatsApp messages captured." : AbstractC6552oM.Q(list, "\n", null, null, new C2225Vk(new SimpleDateFormat("HH:mm", Locale.getDefault()), 1), 30);
    }

    public static boolean z(Context context) {
        return (MayaNotificationListener.a0 && MayaNotificationListener.Z != null) || A(context);
    }

    @Override // defpackage.InterfaceC0160Bn1
    public void a(HI0 hi0, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2) {
        C8711wQ c8711wQ = hi0.k0;
        AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) c8711wQ.d;
        QU1 qu1 = AbstractC0472En1.u0;
        ((AbstractC0472En1) c8711wQ.d).d1(AbstractC0472En1.y0, abstractC0472En1.W0(j, true), c2250Vq0, true, z2);
    }

    @Override // defpackage.LL1
    public void b(int i, Serializable serializable) {
        if (i == 6 || i == 7 || i == 8) {
        }
    }

    @Override // defpackage.InterfaceC9205yF1
    public Typeface c(int i, C1794Rg0 c1794Rg0) {
        return r(null, c1794Rg0, i);
    }

    @Override // defpackage.InterfaceC0160Bn1
    public boolean d(AbstractC2902ai1 abstractC2902ai1) {
        return false;
    }

    @Override // defpackage.InterfaceC0160Bn1
    public int e() {
        return 8;
    }

    @Override // defpackage.InterfaceC9205yF1
    public Typeface f(C1290Mk0 c1290Mk0, C1794Rg0 c1794Rg0, int i) {
        String strJ = c1290Mk0.T;
        int i2 = c1794Rg0.O / 100;
        if (i2 >= 0 && i2 < 2) {
            strJ = AbstractC3708dj.j(strJ, "-thin");
        } else if (2 <= i2 && i2 < 4) {
            strJ = AbstractC3708dj.j(strJ, "-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                strJ = AbstractC3708dj.j(strJ, "-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                strJ = AbstractC3708dj.j(strJ, "-black");
            }
        }
        Typeface typeface = null;
        if (strJ.length() != 0) {
            Typeface typefaceR = r(strJ, c1794Rg0, i);
            if (!AbstractC2894ag3.b(typefaceR, Typeface.create(Typeface.DEFAULT, AbstractC3399ca3.e(i, c1794Rg0))) && !AbstractC2894ag3.b(typefaceR, r(null, c1794Rg0, i))) {
                typeface = typefaceR;
            }
        }
        return typeface == null ? r(c1290Mk0.T, c1794Rg0, i) : typeface;
    }

    @Override // defpackage.InterfaceC0160Bn1
    public boolean g(HI0 hi0) {
        C5137j42 c5137j42O = hi0.o();
        boolean z = false;
        if (c5137j42O != null && c5137j42O.Q) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        Set<KS1> setE = c8890x5.e(C3345cN1.a(KS1.class));
        LS1 ls1 = new LS1();
        ls1.O = new HashMap();
        for (KS1 ks1 : setE) {
            HashMap map = (HashMap) ls1.O;
            ks1.getClass();
            map.put(XV.class, ks1.a);
        }
        return ls1;
    }

    public WM0 v(Context context) {
        WM0 wm0 = WM0.z;
        if (wm0 == null) {
            synchronized (this) {
                wm0 = WM0.z;
                if (wm0 == null) {
                    wm0 = new WM0(context.getApplicationContext());
                    WM0.z = wm0;
                }
            }
        }
        return wm0;
    }

    public C4503gh1 w(Context context) {
        C4503gh1 c4503gh1 = C4503gh1.l;
        if (c4503gh1 == null) {
            synchronized (this) {
                c4503gh1 = C4503gh1.l;
                if (c4503gh1 == null) {
                    c4503gh1 = new C4503gh1(context.getApplicationContext(), 1);
                    C4503gh1.l = c4503gh1;
                }
            }
        }
        return c4503gh1;
    }

    public C5434kA1 x(Context context) {
        C5434kA1 c5434kA1 = C5434kA1.t;
        if (c5434kA1 == null) {
            synchronized (this) {
                c5434kA1 = C5434kA1.t;
                if (c5434kA1 == null) {
                    c5434kA1 = new C5434kA1(context.getApplicationContext());
                    C5434kA1.t = c5434kA1;
                }
            }
        }
        return c5434kA1;
    }

    public C5991mF2 y(Context context) {
        C5991mF2 c5991mF2 = C5991mF2.h;
        if (c5991mF2 == null) {
            synchronized (this) {
                c5991mF2 = C5991mF2.h;
                if (c5991mF2 == null) {
                    c5991mF2 = new C5991mF2(context.getApplicationContext());
                    C5991mF2.h = c5991mF2;
                }
            }
        }
        return c5991mF2;
    }
}
