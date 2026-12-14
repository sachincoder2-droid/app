package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class NY implements InterfaceC5336jo2, InterfaceC2319Wh1, InterfaceC1654Px0, InterfaceC2585Yw, InterfaceC8896x60, InterfaceC1108Kq1 {
    public static final Object R = new Object();
    public static OV2 S;
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;

    public /* synthetic */ NY(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    public static C8795wi3 t(Context context, Intent intent, boolean z) {
        OV2 ov2;
        synchronized (R) {
            try {
                if (S == null) {
                    S = new OV2(context);
                }
                ov2 = S;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return ov2.b(intent).d(new ExecutorC6112mi(1), new C5407k5(14));
        }
        if (C5410k52.i().m(context)) {
            synchronized (AbstractC6571oQ2.b) {
                try {
                    AbstractC6571oQ2.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        AbstractC6571oQ2.c.a(AbstractC6571oQ2.a);
                    }
                    C8795wi3 c8795wi3B = ov2.b(intent);
                    C8019tp2 c8019tp2 = new C8019tp2(intent, 12);
                    c8795wi3B.getClass();
                    c8795wi3B.b.A(new V63(AbstractC2376Wv2.a, c8019tp2));
                    c8795wi3B.p();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            ov2.b(intent);
        }
        return W83.k(-1);
    }

    public boolean A() {
        Integer num = (Integer) this.P;
        return num != null && new ZB0(200, 299, 1).e(num.intValue());
    }

    public SharedPreferences B() {
        return (SharedPreferences) ((C3208br2) this.Q).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:383:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:404:0x0a35 A[PHI: r9 r11 r16 r22 r23 r25 r26 r27 r39 r42
  0x0a35: PHI (r9v25 int) = (r9v22 int), (r9v22 int), (r9v22 int), (r9v26 int), (r9v29 int) binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r11v25 android.util.Range) = 
  (r11v40 android.util.Range)
  (r11v41 android.util.Range)
  (r11v42 android.util.Range)
  (r11v26 android.util.Range)
  (r11v43 android.util.Range)
 binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r16v21 int) = (r16v20 int), (r16v20 int), (r16v20 int), (r16v23 int), (r16v25 int) binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r22v14 int) = (r22v13 int), (r22v13 int), (r22v13 int), (r22v16 int), (r22v19 int) binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r23v14 java.lang.String) = 
  (r23v13 java.lang.String)
  (r23v13 java.lang.String)
  (r23v13 java.lang.String)
  (r23v16 java.lang.String)
  (r23v18 java.lang.String)
 binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r25v7 np2) = (r25v6 np2), (r25v6 np2), (r25v6 np2), (r25v9 np2), (r25v11 np2) binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r26v17 java.util.List) = 
  (r26v16 java.util.List)
  (r26v16 java.util.List)
  (r26v16 java.util.List)
  (r26v19 java.util.List)
  (r26v25 java.util.List)
 binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r27v15 java.util.List) = 
  (r27v14 java.util.List)
  (r27v14 java.util.List)
  (r27v14 java.util.List)
  (r27v17 java.util.List)
  (r27v23 java.util.List)
 binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r39v7 android.util.Range[]) = 
  (r39v12 android.util.Range[])
  (r39v13 android.util.Range[])
  (r39v14 android.util.Range[])
  (r39v15 android.util.Range[])
  (r39v11 android.util.Range[])
 binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]
  0x0a35: PHI (r42v13 java.util.List) = 
  (r42v12 java.util.List)
  (r42v12 java.util.List)
  (r42v12 java.util.List)
  (r42v15 java.util.List)
  (r42v17 java.util.List)
 binds: [B:412:0x0a52, B:417:0x0a73, B:420:0x0a7e, B:398:0x0a0c, B:366:0x0986] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:411:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:419:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:468:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:46:0x017a  */
    /* JADX WARN: Code duplicated, block: B:499:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:501:0x0c71 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:502:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:505:0x0c7d  */
    /* JADX WARN: Code duplicated, block: B:507:0x0c8d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:508:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c97 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:512:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:517:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:520:0x0cb2  */
    /* JADX WARN: Code duplicated, block: B:526:0x0cca  */
    /* JADX WARN: Code duplicated, block: B:528:0x0ce4  */
    /* JADX WARN: Code duplicated, block: B:530:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:532:0x0cee  */
    /* JADX WARN: Code duplicated, block: B:534:0x0cf2  */
    /* JADX WARN: Code duplicated, block: B:536:0x0cf6  */
    /* JADX WARN: Code duplicated, block: B:544:0x0d14  */
    /* JADX WARN: Code duplicated, block: B:549:0x0d25  */
    /* JADX WARN: Code duplicated, block: B:555:0x0d5a  */
    /* JADX WARN: Code duplicated, block: B:557:0x0d6e  */
    /* JADX WARN: Code duplicated, block: B:559:0x0d80  */
    /* JADX WARN: Code duplicated, block: B:561:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:563:0x0d8a  */
    /* JADX WARN: Code duplicated, block: B:565:0x0d8e  */
    /* JADX WARN: Code duplicated, block: B:567:0x0d92  */
    /* JADX WARN: Code duplicated, block: B:577:0x0db2  */
    /* JADX WARN: Code duplicated, block: B:579:0x0dbe  */
    /* JADX WARN: Code duplicated, block: B:581:0x0dd6  */
    /* JADX WARN: Code duplicated, block: B:640:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0deb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0da8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x0da2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0d9c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:0x0c77 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x0c91 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x0ca0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:0x0cc0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:0x0d0e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x0d08 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0d02 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x0d45 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:0x0d1f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0268  */
    /* JADX WARN: Code duplicated, block: B:92:0x0272  */
    /* JADX WARN: Multi-variable type inference failed */
    public Pair C(int i, String str, ArrayList arrayList, HashMap map) {
        W30 w30;
        int i2;
        int i3;
        boolean z;
        int i4;
        ArrayList<QI2> arrayList2;
        HashMap map2;
        HashMap map3;
        ArrayList arrayList3;
        HashMap map4;
        HashMap map5;
        HashMap map6;
        String str2;
        Range range;
        List list;
        String str3;
        List list2;
        HashMap map7;
        List list3;
        String str4;
        Range range2;
        HashMap map8;
        List list4;
        int i5;
        List list5;
        List list6;
        List list7;
        int i6;
        int i7;
        String str5;
        List list8;
        C6412np2 c6412np2;
        Object obj;
        HashMap map9;
        boolean z2;
        boolean z3;
        Iterator it;
        Iterator it2;
        C8540vm c8540vm;
        C3500cy c3500cyA;
        C6661ol c6661ol;
        C3500cy c3500cyA2;
        HashMap map10;
        Size size;
        Range range3;
        W30 w31;
        Range range4;
        C0358Dl c0358Dl;
        Long l;
        long j;
        int i8;
        long j2;
        HashMap map11;
        QI2 qi2;
        C8540vm c8540vm2;
        C3500cy c3500cyA3;
        C6661ol c6661ol2;
        C3500cy c3500cyA4;
        Size size2;
        Range range5;
        W30 w32;
        Range range6;
        Range range7;
        Range[] rangeArr;
        int i9;
        Range[] rangeArr2;
        String str6;
        List list9;
        C6412np2 c6412np3;
        Range[] rangeArr3;
        int iE;
        int iIntValue;
        int iF;
        Range range8;
        Range[] rangeArr4;
        Range range9;
        int i10;
        int i11;
        String str7;
        Range range10;
        ArrayList arrayList4;
        List listD;
        long[] jArr;
        int outputMinFrameDuration;
        int i12;
        Size sizeC;
        Range range11;
        int outputMinFrameDuration2;
        Iterator it3;
        W30 w33;
        ArrayList arrayList5;
        W30 w30U;
        Iterator it4;
        W30 w34;
        C7416rb c7416rb;
        W30 w30A;
        ArrayList arrayList6;
        HashMap map12 = map;
        Re3.b("No new use cases to be bound.", !map.isEmpty());
        C6412np2 c6412np4 = (C6412np2) ((HashMap) this.P).get(str);
        if (c6412np4 == null) {
            throw new IllegalArgumentException(AbstractC1329Mu.h("No such camera id in supported combination list: ", str));
        }
        C6723p00 c6723p00 = c6412np4.s;
        c6723p00.b = c6723p00.a();
        if (c6412np4.q == null) {
            c6412np4.b();
        } else {
            Size sizeE = c6412np4.s.e();
            C0362Dm c0362Dm = c6412np4.q;
            c6412np4.q = new C0362Dm(c0362Dm.a, c0362Dm.b, sizeE, c0362Dm.d, c0362Dm.e, c0362Dm.f, c0362Dm.g);
        }
        ArrayList<QI2> arrayList7 = new ArrayList(map.keySet());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            Integer num = (Integer) ((QI2) it5.next()).d(QI2.H, 0);
            num.getClass();
            if (!arrayList9.contains(num)) {
                arrayList9.add(num);
            }
        }
        Collections.sort(arrayList9);
        Collections.reverse(arrayList9);
        Iterator it6 = arrayList9.iterator();
        while (it6.hasNext()) {
            int iIntValue2 = ((Integer) it6.next()).intValue();
            for (QI2 qi3 : arrayList7) {
                if (iIntValue2 == ((Integer) qi3.d(QI2.H, 0)).intValue()) {
                    arrayList8.add(Integer.valueOf(arrayList7.indexOf(qi3)));
                }
            }
        }
        C7416rb c7416rb2 = c6412np4.v;
        c7416rb2.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            linkedHashSet.add(((C6661ol) it7.next()).d);
        }
        LS1 ls1 = (LS1) c7416rb2.R;
        Set setA = ((InterfaceC2727a40) ls1.O).a();
        HashSet hashSet = new HashSet(setA);
        Iterator it8 = linkedHashSet.iterator();
        while (it8.hasNext()) {
            C7416rb.z(hashSet, (W30) it8.next(), ls1);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator it9 = arrayList8.iterator();
        while (true) {
            boolean zHasNext = it9.hasNext();
            w30 = W30.c;
            if (!zHasNext) {
                break;
            }
            QI2 qi4 = (QI2) arrayList7.get(((Integer) it9.next()).intValue());
            W30 w35 = (W30) qi4.d(InterfaceC9657zx0.l, w30);
            w35.getClass();
            if (w35.equals(w30)) {
                arrayList12.add(qi4);
                arrayList6 = arrayList7;
            } else {
                int i13 = w35.a;
                arrayList6 = arrayList7;
                if (i13 != 2) {
                    int i14 = w35.b;
                    if ((i13 == 0 || i14 != 0) && (i13 != 0 || i14 == 0)) {
                        arrayList10.add(qi4);
                    } else {
                        arrayList11.add(qi4);
                    }
                } else {
                    arrayList11.add(qi4);
                }
            }
            arrayList7 = arrayList6;
        }
        ArrayList arrayList13 = arrayList7;
        HashMap map13 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList14 = new ArrayList();
        arrayList14.addAll(arrayList10);
        arrayList14.addAll(arrayList11);
        arrayList14.addAll(arrayList12);
        Iterator it10 = arrayList14.iterator();
        while (it10.hasNext()) {
            QI2 qi5 = (QI2) it10.next();
            W30 w36 = (W30) qi5.d(InterfaceC9657zx0.l, w30);
            w36.getClass();
            if (!w36.b()) {
                W30 w37 = W30.d;
                it3 = it10;
                int i15 = w36.a;
                w33 = w30;
                int i16 = w36.b;
                arrayList5 = arrayList8;
                if (i15 != 1 || i16 != 0) {
                    w30U = C7416rb.u(w36, linkedHashSet, hashSet);
                    if (w30U != null) {
                        w36.toString();
                        w30U.toString();
                    } else {
                        w30U = C7416rb.u(w36, linkedHashSet2, hashSet);
                        if (w30U != null) {
                            w36.toString();
                            w30U.toString();
                        } else if (C7416rb.m(w36, w37, hashSet)) {
                            w36.toString();
                            w37.toString();
                            c7416rb = c7416rb2;
                            w30U = w37;
                        } else if (i15 == 2 && (i16 == 10 || i16 == 0)) {
                            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                            if (Build.VERSION.SDK_INT >= 33) {
                                w30A = Y30.a((C9124xy) c7416rb2.Q);
                                if (w30A != null) {
                                    linkedHashSet3.add(w30A);
                                }
                            } else {
                                w30A = null;
                            }
                            linkedHashSet3.add(W30.e);
                            W30 w30U2 = C7416rb.u(w36, linkedHashSet3, hashSet);
                            if (w30U2 != null) {
                                w30U2.equals(w30A);
                                w36.toString();
                                w30U2.toString();
                                c7416rb = c7416rb2;
                                w30U = w30U2;
                            } else {
                                it4 = hashSet.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        w34 = (W30) it4.next();
                                        c7416rb = c7416rb2;
                                        Re3.f("Candidate dynamic range must be fully specified.", w34.b());
                                        if (w34.equals(w37)) {
                                            w36.toString();
                                            w34.toString();
                                            w30U = w34;
                                        }
                                        c7416rb2 = c7416rb;
                                    } else {
                                        c7416rb = c7416rb2;
                                        w30U = null;
                                    }
                                }
                            }
                        } else {
                            it4 = hashSet.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    w34 = (W30) it4.next();
                                    c7416rb = c7416rb2;
                                    Re3.f("Candidate dynamic range must be fully specified.", w34.b());
                                    if (!w34.equals(w37) && C7416rb.j(w36, w34)) {
                                        w36.toString();
                                        w34.toString();
                                        w30U = w34;
                                    } else {
                                        c7416rb2 = c7416rb;
                                    }
                                } else {
                                    c7416rb = c7416rb2;
                                    w30U = null;
                                }
                            }
                        }
                    }
                    c7416rb = c7416rb2;
                } else if (hashSet.contains(w37)) {
                    c7416rb = c7416rb2;
                    w30U = w37;
                } else {
                    c7416rb = c7416rb2;
                    w30U = null;
                }
            } else if (hashSet.contains(w36)) {
                c7416rb = c7416rb2;
                it3 = it10;
                w33 = w30;
                arrayList5 = arrayList8;
                w30U = w36;
            } else {
                c7416rb = c7416rb2;
                it3 = it10;
                w33 = w30;
                arrayList5 = arrayList8;
                w30U = null;
            }
            if (w30U == null) {
                String str8 = (String) qi5.h(InterfaceC1960Sv2.A);
                String strJoin = TextUtils.join("\n  ", setA);
                String strJoin2 = TextUtils.join("\n  ", hashSet);
                StringBuilder sb = new StringBuilder("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  ");
                sb.append(str8);
                sb.append("\nRequested dynamic range:\n  ");
                sb.append(w36);
                sb.append("\nSupported dynamic ranges:\n  ");
                throw new IllegalArgumentException(AbstractC1329Mu.i(strJoin, "\nConstrained set of concurrent dynamic ranges:\n  ", strJoin2, sb));
            }
            C7416rb.z(hashSet, w30U, ls1);
            map13.put(qi5, w30U);
            if (!linkedHashSet.contains(w30U)) {
                linkedHashSet2.add(w30U);
            }
            c7416rb2 = c7416rb;
            it10 = it3;
            w30 = w33;
            arrayList8 = arrayList5;
        }
        ArrayList arrayList15 = arrayList8;
        Iterator it11 = map13.values().iterator();
        while (true) {
            if (!it11.hasNext()) {
                i2 = 10;
                i3 = 8;
                break;
            }
            i2 = 10;
            if (((W30) it11.next()).b == 10) {
                i3 = 10;
                break;
            }
        }
        if (i != 0 && i3 == i2) {
            throw new IllegalArgumentException(AbstractC1329Mu.j(new StringBuilder("Camera device id is "), c6412np4.g, ". 10 bit dynamic range is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
        }
        C8808wm c8808wm = new C8808wm(i, i3);
        ArrayList arrayList16 = new ArrayList();
        Iterator it12 = arrayList.iterator();
        while (it12.hasNext()) {
            arrayList16.add(((C6661ol) it12.next()).a);
        }
        C3611dN c3611dN = new C3611dN(false);
        for (QI2 qi6 : map.keySet()) {
            List list10 = (List) map12.get(qi6);
            Re3.b("No available output size is found for " + qi6 + ".", (list10 == null || list10.isEmpty()) ? false : true);
            Size size3 = (Size) Collections.min(list10, c3611dN);
            int iO = qi6.o();
            arrayList16.add(C9076xm.a(c8808wm.a, iO, size3, c6412np4.h(iO)));
        }
        boolean zA = c6412np4.a(c8808wm, arrayList16);
        String str9 = " New configs: ";
        String str10 = "No supported surface combination is found for camera device - Id : ";
        if (!zA) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + c6412np4.g + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList + " New configs: " + arrayList13);
        }
        Iterator it13 = arrayList.iterator();
        Range rangeIntersect = null;
        while (it13.hasNext()) {
            Range range12 = ((C6661ol) it13.next()).g;
            if (rangeIntersect == null) {
                rangeIntersect = range12;
            } else if (range12 != null) {
                try {
                    rangeIntersect = rangeIntersect.intersect(range12);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        Iterator it14 = arrayList15.iterator();
        Range range13 = rangeIntersect;
        while (it14.hasNext()) {
            ArrayList arrayList17 = arrayList13;
            Range rangeIntersect2 = (Range) ((QI2) arrayList17.get(((Integer) it14.next()).intValue())).d(QI2.J, null);
            if (range13 == null) {
                range13 = rangeIntersect2;
            } else if (rangeIntersect2 != null) {
                try {
                    rangeIntersect2 = range13.intersect(rangeIntersect2);
                    range13 = rangeIntersect2;
                } catch (IllegalArgumentException unused2) {
                }
            }
            arrayList13 = arrayList17;
        }
        ArrayList arrayList18 = arrayList13;
        HashMap map14 = new HashMap();
        Iterator it15 = map.keySet().iterator();
        while (it15.hasNext()) {
            QI2 qi7 = (QI2) it15.next();
            ArrayList arrayList19 = new ArrayList();
            HashMap map15 = new HashMap();
            for (Size size4 : (List) map12.get(qi7)) {
                int iO2 = qi7.o();
                Iterator it16 = it15;
                String str11 = str10;
                C9076xm c9076xmA = C9076xm.a(c8808wm.a, iO2, size4, c6412np4.h(iO2));
                if (range13 != null) {
                    range11 = range13;
                    try {
                        outputMinFrameDuration2 = (int) (1.0E9d / ((StreamConfigurationMap) c6412np4.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(iO2, size4));
                    } catch (Exception unused3) {
                        outputMinFrameDuration2 = 0;
                    }
                } else {
                    range11 = range13;
                    outputMinFrameDuration2 = Reader.READ_DONE;
                }
                EnumC6948pp2 enumC6948pp2 = c9076xmA.b;
                Set hashSet2 = (Set) map15.get(enumC6948pp2);
                if (hashSet2 == null) {
                    hashSet2 = new HashSet();
                    map15.put(enumC6948pp2, hashSet2);
                }
                if (!hashSet2.contains(Integer.valueOf(outputMinFrameDuration2))) {
                    arrayList19.add(size4);
                    hashSet2.add(Integer.valueOf(outputMinFrameDuration2));
                }
                it15 = it16;
                str10 = str11;
                range13 = range11;
            }
            map14.put(qi7, arrayList19);
            map12 = map;
        }
        Range range14 = range13;
        String str12 = str10;
        ArrayList arrayList20 = new ArrayList();
        Iterator it17 = arrayList15.iterator();
        while (it17.hasNext()) {
            QI2 qi8 = (QI2) arrayList18.get(((Integer) it17.next()).intValue());
            List<Size> list11 = (List) map14.get(qi8);
            int iO3 = qi8.o();
            c6412np4.t.getClass();
            if (iO3 == 35) {
                i12 = 2;
            } else if (iO3 == 256) {
                i12 = 3;
            } else {
                i12 = iO3 == 32 ? 4 : 1;
            }
            if (((U80) c6412np4.u.P) != null && (sizeC = U80.c(i12)) != null) {
                ArrayList arrayList21 = new ArrayList();
                arrayList21.add(sizeC);
                for (Size size5 : list11) {
                    if (!size5.equals(sizeC)) {
                        arrayList21.add(size5);
                    }
                }
                list11 = arrayList21;
            }
            arrayList20.add(list11);
        }
        Iterator it18 = arrayList20.iterator();
        int size6 = 1;
        while (it18.hasNext()) {
            size6 *= ((List) it18.next()).size();
        }
        if (size6 == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList22 = new ArrayList();
        for (int i17 = 0; i17 < size6; i17++) {
            arrayList22.add(new ArrayList());
        }
        int size7 = size6 / ((List) arrayList20.get(0)).size();
        int i18 = size6;
        int i19 = 0;
        while (i19 < arrayList20.size()) {
            List list12 = (List) arrayList20.get(i19);
            int i20 = 0;
            while (i20 < size6) {
                ((List) arrayList22.get(i20)).add((Size) list12.get((i20 % i18) / size7));
                i20++;
                size6 = size6;
            }
            int i21 = size6;
            if (i19 < arrayList20.size() - 1) {
                i18 = size7;
                size7 /= ((List) arrayList20.get(i19 + 1)).size();
            }
            i19++;
            size6 = i21;
        }
        HashMap map16 = new HashMap();
        HashMap map17 = new HashMap();
        HashMap map18 = new HashMap();
        HashMap map19 = new HashMap();
        C0358Dl c0358Dl2 = AbstractC5065in2.a;
        Iterator it19 = arrayList.iterator();
        while (true) {
            if (!it19.hasNext()) {
                Iterator it20 = arrayList18.iterator();
                while (true) {
                    if (!it20.hasNext()) {
                        z = false;
                        break;
                    }
                    QI2 qi9 = (QI2) it20.next();
                    if (AbstractC5065in2.c(qi9, qi9.m())) {
                    }
                }
            } else {
                C6661ol c6661ol3 = (C6661ol) it19.next();
                if (AbstractC5065in2.c(c6661ol3.f, (SI2) c6661ol3.e.get(0))) {
                }
            }
            z = true;
            break;
        }
        Iterator it21 = arrayList.iterator();
        int iMin = Reader.READ_DONE;
        while (it21.hasNext()) {
            C6661ol c6661ol4 = (C6661ol) it21.next();
            Iterator it22 = it21;
            HashMap map20 = map19;
            HashMap map21 = map18;
            try {
                outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) c6412np4.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(c6661ol4.b, c6661ol4.c));
            } catch (Exception unused4) {
                outputMinFrameDuration = 0;
            }
            iMin = Math.min(iMin, outputMinFrameDuration);
            it21 = it22;
            map19 = map20;
            map18 = map21;
        }
        HashMap map22 = map19;
        HashMap map23 = map18;
        String str13 = "SurfaceConfig does not map to any use case";
        if (!c6412np4.o || z) {
            i4 = iMin;
            arrayList2 = arrayList18;
            map2 = map17;
            map3 = map16;
            arrayList3 = arrayList22;
            map4 = map13;
            map5 = map22;
            map6 = map23;
            str2 = str12;
            range = range14;
            list = null;
            str3 = "SurfaceConfig does not map to any use case";
            list2 = null;
        } else {
            Iterator it23 = arrayList22.iterator();
            List list13 = null;
            Range range15 = range14;
            loop23: while (true) {
                if (!it23.hasNext()) {
                    i4 = iMin;
                    map2 = map17;
                    map3 = map16;
                    arrayList3 = arrayList22;
                    map4 = map13;
                    map6 = map23;
                    str7 = str12;
                    range10 = range15;
                    str3 = str13;
                    arrayList4 = arrayList18;
                    map5 = map22;
                    list = null;
                    listD = list13;
                    break;
                }
                i4 = iMin;
                HashMap map24 = map22;
                map4 = map13;
                list = null;
                str3 = str13;
                arrayList3 = arrayList22;
                map2 = map17;
                range10 = range15;
                map3 = map16;
                arrayList4 = arrayList18;
                int i22 = 0;
                str7 = str12;
                listD = c6412np4.d(c8808wm, (List) c6412np4.g(i, arrayList, (List) it23.next(), arrayList18, arrayList15, i4, map23, map24).first);
                if (listD != null) {
                    int i23 = 0;
                    while (true) {
                        if (i23 < listD.size()) {
                            long j3 = ((C9076xm) listD.get(i23)).c;
                            map6 = map23;
                            boolean zContainsKey = map6.containsKey(Integer.valueOf(i23));
                            SI2 si2 = SI2.S;
                            if (zContainsKey) {
                                C6661ol c6661ol5 = (C6661ol) map6.get(Integer.valueOf(i23));
                                int size8 = c6661ol5.e.size();
                                List list14 = c6661ol5.e;
                                if (size8 == 1) {
                                    si2 = (SI2) list14.get(i22);
                                }
                                if (AbstractC5065in2.b(si2, j3, list14)) {
                                    map5 = map24;
                                    i23++;
                                    map24 = map5;
                                    map23 = map6;
                                    i22 = 0;
                                } else {
                                    map5 = map24;
                                    listD = null;
                                }
                            } else {
                                map5 = map24;
                                if (!map5.containsKey(Integer.valueOf(i23))) {
                                    throw new AssertionError(str3);
                                }
                                QI2 qi10 = (QI2) map5.get(Integer.valueOf(i23));
                                if (!AbstractC5065in2.b(qi10.m(), j3, qi10.m() == si2 ? (List) ((C4798hn2) qi10).h(C4798hn2.P) : Collections.emptyList())) {
                                    listD = null;
                                }
                                i23++;
                                map24 = map5;
                                map23 = map6;
                                i22 = 0;
                            }
                        } else {
                            map5 = map24;
                            map6 = map23;
                        }
                    }
                } else {
                    map5 = map24;
                    map6 = map23;
                }
                if (listD != null) {
                    C9124xy c9124xy = c6412np4.i;
                    if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) c9124xy.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && jArr.length != 0) {
                        HashSet hashSet3 = new HashSet();
                        for (long j4 : jArr) {
                            hashSet3.add(Long.valueOf(j4));
                        }
                        Iterator it24 = listD.iterator();
                        do {
                            if (!it24.hasNext()) {
                                break loop23;
                            }
                        } while (hashSet3.contains(Long.valueOf(((C9076xm) it24.next()).c)));
                    }
                    list13 = null;
                } else {
                    list13 = listD;
                }
                map6.clear();
                map5.clear();
                iMin = i4;
                map22 = map5;
                map23 = map6;
                str13 = str3;
                map13 = map4;
                arrayList22 = arrayList3;
                arrayList18 = arrayList4;
                range15 = range10;
                map17 = map2;
                str12 = str7;
                map16 = map3;
            }
            if (listD == null && !zA) {
                throw new IllegalArgumentException(str7 + c6412np4.g + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList + " New configs: " + arrayList4);
            }
            arrayList2 = arrayList4;
            str2 = str7;
            list2 = listD;
            range = range10;
        }
        Iterator it25 = arrayList3.iterator();
        List list15 = list;
        List list16 = list15;
        int i24 = Reader.READ_DONE;
        int iIntValue3 = Reader.READ_DONE;
        boolean z4 = false;
        boolean z5 = false;
        Range range16 = range;
        while (true) {
            if (!it25.hasNext()) {
                map7 = map5;
                list3 = list2;
                str4 = str9;
                range2 = range16;
                map8 = map6;
                list4 = list15;
                i5 = i24;
                list5 = list16;
                break;
            }
            List list17 = (List) it25.next();
            int i25 = i24;
            int i26 = iIntValue3;
            map7 = map5;
            str4 = str9;
            map8 = map6;
            list3 = list2;
            Pair pairG = c6412np4.g(i, arrayList, list17, arrayList2, arrayList15, i4, null, null);
            List list18 = (List) pairG.first;
            iIntValue3 = ((Integer) pairG.second).intValue();
            Range range17 = range16;
            int i27 = i4;
            boolean z6 = range17 == null || i27 <= iIntValue3 || iIntValue3 >= ((Integer) range17.getLower()).intValue();
            if (z4 || !c6412np4.a(c8808wm, list18)) {
                i10 = i26;
            } else {
                i10 = i26;
                if (i10 == Integer.MAX_VALUE || i10 < iIntValue3) {
                    i10 = iIntValue3;
                    list15 = list17;
                }
                if (z6) {
                    if (z5) {
                        list5 = list16;
                        list4 = list17;
                        i5 = i25;
                        range2 = range17;
                        break;
                    }
                    i10 = iIntValue3;
                    list15 = list17;
                    z4 = true;
                }
            }
            if (list3 == null || z5 || c6412np4.d(c8808wm, list18) == null) {
                i11 = i25;
            } else {
                i11 = i25;
                if (i11 == Integer.MAX_VALUE || i11 < iIntValue3) {
                    i11 = iIntValue3;
                    list16 = list17;
                }
                if (!z6) {
                    continue;
                } else {
                    if (z4) {
                        list4 = list15;
                        list5 = list17;
                        iIntValue3 = i10;
                        i5 = iIntValue3;
                        range2 = range17;
                        break;
                    }
                    i11 = iIntValue3;
                    list16 = list17;
                    z5 = true;
                }
            }
            i4 = i27;
            range16 = range17;
            iIntValue3 = i10;
            list2 = list3;
            map6 = map8;
            map5 = map7;
            str9 = str4;
            i24 = i11;
        }
        if (list4 == null) {
            throw new IllegalArgumentException(str2 + c6412np4.g + " and Hardware level: " + c6412np4.k + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList + str4 + arrayList2);
        }
        if (range2 != null) {
            Range range18 = C8540vm.e;
            if (range2.equals(range18) || (rangeArr = (Range[]) c6412np4.i.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) == null) {
                list6 = list4;
                list7 = list5;
                i6 = i5;
                i7 = iIntValue3;
                str5 = str3;
                range7 = range18;
                break;
            }
            Range range19 = new Range(Integer.valueOf(Math.min(((Integer) range2.getLower()).intValue(), iIntValue3)), Integer.valueOf(Math.min(((Integer) range2.getUpper()).intValue(), iIntValue3)));
            int length = rangeArr.length;
            int i28 = 0;
            int iF2 = 0;
            range18 = range18;
            Range[] rangeArr5 = rangeArr;
            while (true) {
                if (i28 >= length) {
                    list6 = list4;
                    list7 = list5;
                    i6 = i5;
                    i7 = iIntValue3;
                    str5 = str3;
                    range7 = range18;
                    break;
                }
                Range range20 = rangeArr5[i28];
                int i29 = length;
                if (iIntValue3 >= ((Integer) range20.getLower()).intValue()) {
                    boolean zEquals = range18.equals(C8540vm.e);
                    range18 = range18;
                    if (zEquals) {
                        range18 = range20;
                    }
                    if (range20.equals(range19)) {
                        list6 = list4;
                        list7 = list5;
                        i6 = i5;
                        i7 = iIntValue3;
                        str5 = str3;
                        range7 = range20;
                        break;
                    }
                    try {
                        int iF3 = C6412np2.f(range20.intersect(range19));
                        if (iF2 == 0) {
                            list4 = list4;
                            list5 = list5;
                            iF2 = iF3;
                            i9 = i5;
                            iIntValue3 = iIntValue3;
                            rangeArr2 = rangeArr5;
                            str6 = str3;
                            list9 = list3;
                            c6412np3 = c6412np4;
                            range8 = range20;
                        } else {
                            if (iF3 >= iF2) {
                                i9 = i5;
                                double dF = C6412np2.f(range18.intersect(range19));
                                try {
                                    rangeArr2 = rangeArr5;
                                    try {
                                        iIntValue3 = iIntValue3;
                                        double dF2 = C6412np2.f(range20.intersect(range19));
                                        str6 = str3;
                                        try {
                                            list9 = list3;
                                            c6412np3 = c6412np4;
                                            double dF3 = dF2 / ((double) C6412np2.f(range20));
                                            try {
                                                list4 = list4;
                                                list5 = list5;
                                                double dF4 = dF / ((double) C6412np2.f(range18));
                                                if (dF2 > dF) {
                                                    if (dF3 < 0.5d) {
                                                        range18 = range18;
                                                        if (dF3 >= dF4) {
                                                            range18 = range20;
                                                        }
                                                    } else {
                                                        range18 = range20;
                                                    }
                                                } else if (dF2 == dF) {
                                                    range18 = range18;
                                                    if (dF3 > dF4) {
                                                        range18 = range20;
                                                    } else if (dF3 == dF4) {
                                                        int iIntValue4 = ((Integer) range20.getLower()).intValue();
                                                        int iIntValue5 = ((Integer) range18.getLower()).intValue();
                                                        range18 = range18;
                                                        if (iIntValue4 > iIntValue5) {
                                                            range18 = range20;
                                                        }
                                                    }
                                                } else {
                                                    range18 = range18;
                                                    if (dF4 < 0.5d) {
                                                        range18 = range18;
                                                        if (dF3 > dF4) {
                                                            range18 = range20;
                                                        }
                                                    }
                                                }
                                                try {
                                                    iF2 = C6412np2.f(range19.intersect(range18));
                                                    range9 = range18;
                                                    rangeArr4 = rangeArr2;
                                                } catch (IllegalArgumentException unused5) {
                                                    if (iF2 == 0) {
                                                        iE = C6412np2.e(range20, range19);
                                                        range8 = range20;
                                                        rangeArr2 = rangeArr2;
                                                        if (iE < C6412np2.e(range18, range19)) {
                                                            if (C6412np2.e(range20, range19) == C6412np2.e(range18, range19)) {
                                                                iIntValue = ((Integer) range20.getLower()).intValue();
                                                                range8 = range20;
                                                                rangeArr2 = rangeArr2;
                                                                if (iIntValue <= ((Integer) range18.getUpper()).intValue()) {
                                                                    iF = C6412np2.f(range20);
                                                                    range8 = range20;
                                                                    rangeArr2 = rangeArr2;
                                                                    if (iF < C6412np2.f(range18)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i28++;
                                                    rangeArr5 = rangeArr2;
                                                    list3 = list9;
                                                    i5 = i9;
                                                    length = i29;
                                                    iIntValue3 = iIntValue3;
                                                    str3 = str6;
                                                    c6412np4 = c6412np3;
                                                    list4 = list4;
                                                    list5 = list5;
                                                    range18 = range18;
                                                }
                                            } catch (IllegalArgumentException unused6) {
                                                list4 = list4;
                                                list5 = list5;
                                            }
                                        } catch (IllegalArgumentException unused7) {
                                            list4 = list4;
                                            list5 = list5;
                                            rangeArr2 = rangeArr2;
                                            list9 = list3;
                                            c6412np3 = c6412np4;
                                            if (iF2 == 0) {
                                                iE = C6412np2.e(range20, range19);
                                                range8 = range20;
                                                rangeArr2 = rangeArr2;
                                                if (iE < C6412np2.e(range18, range19)) {
                                                    range18 = range8;
                                                } else if (C6412np2.e(range20, range19) == C6412np2.e(range18, range19)) {
                                                    iIntValue = ((Integer) range20.getLower()).intValue();
                                                    range8 = range20;
                                                    rangeArr2 = rangeArr2;
                                                    if (iIntValue <= ((Integer) range18.getUpper()).intValue()) {
                                                        range18 = range8;
                                                    } else {
                                                        iF = C6412np2.f(range20);
                                                        range8 = range20;
                                                        rangeArr2 = rangeArr2;
                                                        if (iF < C6412np2.f(range18)) {
                                                            range18 = range8;
                                                        }
                                                    }
                                                }
                                            }
                                            i28++;
                                            rangeArr5 = rangeArr2;
                                            list3 = list9;
                                            i5 = i9;
                                            length = i29;
                                            iIntValue3 = iIntValue3;
                                            str3 = str6;
                                            c6412np4 = c6412np3;
                                            list4 = list4;
                                            list5 = list5;
                                            range18 = range18;
                                        }
                                    } catch (IllegalArgumentException unused8) {
                                        list4 = list4;
                                        list5 = list5;
                                        rangeArr3 = rangeArr2;
                                        str6 = str3;
                                        rangeArr2 = rangeArr3;
                                        list9 = list3;
                                        c6412np3 = c6412np4;
                                        if (iF2 == 0) {
                                            iE = C6412np2.e(range20, range19);
                                            range8 = range20;
                                            rangeArr2 = rangeArr2;
                                            if (iE < C6412np2.e(range18, range19)) {
                                                range18 = range8;
                                            } else if (C6412np2.e(range20, range19) == C6412np2.e(range18, range19)) {
                                                iIntValue = ((Integer) range20.getLower()).intValue();
                                                range8 = range20;
                                                rangeArr2 = rangeArr2;
                                                if (iIntValue <= ((Integer) range18.getUpper()).intValue()) {
                                                    range18 = range8;
                                                } else {
                                                    iF = C6412np2.f(range20);
                                                    range8 = range20;
                                                    rangeArr2 = rangeArr2;
                                                    if (iF < C6412np2.f(range18)) {
                                                        range18 = range8;
                                                    }
                                                }
                                            }
                                        }
                                        i28++;
                                        rangeArr5 = rangeArr2;
                                        list3 = list9;
                                        i5 = i9;
                                        length = i29;
                                        iIntValue3 = iIntValue3;
                                        str3 = str6;
                                        c6412np4 = c6412np3;
                                        list4 = list4;
                                        list5 = list5;
                                        range18 = range18;
                                    }
                                } catch (IllegalArgumentException unused9) {
                                    rangeArr3 = rangeArr5;
                                    str6 = str3;
                                    rangeArr2 = rangeArr3;
                                    list9 = list3;
                                    c6412np3 = c6412np4;
                                    if (iF2 == 0) {
                                        iE = C6412np2.e(range20, range19);
                                        range8 = range20;
                                        rangeArr2 = rangeArr2;
                                        if (iE < C6412np2.e(range18, range19)) {
                                            range18 = range8;
                                        } else if (C6412np2.e(range20, range19) == C6412np2.e(range18, range19)) {
                                            iIntValue = ((Integer) range20.getLower()).intValue();
                                            range8 = range20;
                                            rangeArr2 = rangeArr2;
                                            if (iIntValue <= ((Integer) range18.getUpper()).intValue()) {
                                                range18 = range8;
                                            } else {
                                                iF = C6412np2.f(range20);
                                                range8 = range20;
                                                rangeArr2 = rangeArr2;
                                                if (iF < C6412np2.f(range18)) {
                                                    range18 = range8;
                                                }
                                            }
                                        }
                                    }
                                    i28++;
                                    rangeArr5 = rangeArr2;
                                    list3 = list9;
                                    i5 = i9;
                                    length = i29;
                                    iIntValue3 = iIntValue3;
                                    str3 = str6;
                                    c6412np4 = c6412np3;
                                    list4 = list4;
                                    list5 = list5;
                                    range18 = range18;
                                }
                            } else {
                                list4 = list4;
                                list5 = list5;
                                i9 = i5;
                                iIntValue3 = iIntValue3;
                                rangeArr4 = rangeArr5;
                                str6 = str3;
                                list9 = list3;
                                c6412np3 = c6412np4;
                                range9 = range18;
                            }
                            range8 = range9;
                            rangeArr2 = rangeArr4;
                        }
                    } catch (IllegalArgumentException unused10) {
                        i9 = i5;
                    }
                    range18 = range8;
                } else {
                    list4 = list4;
                    list5 = list5;
                    i9 = i5;
                    iIntValue3 = iIntValue3;
                    rangeArr2 = rangeArr5;
                    str6 = str3;
                    list9 = list3;
                    c6412np3 = c6412np4;
                }
                i28++;
                rangeArr5 = rangeArr2;
                list3 = list9;
                i5 = i9;
                length = i29;
                iIntValue3 = iIntValue3;
                str3 = str6;
                c6412np4 = c6412np3;
                list4 = list4;
                list5 = list5;
                range18 = range18;
            }
            list8 = list3;
            c6412np2 = c6412np4;
            obj = range7;
        } else {
            list6 = list4;
            list7 = list5;
            i6 = i5;
            i7 = iIntValue3;
            str5 = str3;
            list8 = list3;
            c6412np2 = c6412np4;
            obj = list;
        }
        for (QI2 qi11 : arrayList2) {
            ArrayList arrayList23 = arrayList15;
            List list19 = list6;
            Size size9 = (Size) list19.get(arrayList23.indexOf(Integer.valueOf(arrayList2.indexOf(qi11))));
            Range range21 = C8540vm.e;
            if (size9 == null) {
                throw new NullPointerException("Null resolution");
            }
            Range range22 = C8540vm.e;
            if (range22 == 0) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            HashMap map25 = map4;
            W30 w38 = (W30) map25.get(qi11);
            w38.getClass();
            C2911ak1 c2911ak1G = C2911ak1.g();
            C0358Dl c0358Dl3 = C3500cy.W;
            if (qi11.a(c0358Dl3)) {
                c2911ak1G.p(c0358Dl3, (Long) qi11.h(c0358Dl3));
            }
            C0358Dl c0358Dl4 = QI2.K;
            if (qi11.a(c0358Dl4)) {
                c2911ak1G.p(c0358Dl4, (Boolean) qi11.h(c0358Dl4));
            }
            C0358Dl c0358Dl5 = C0091Aw0.P;
            if (qi11.a(c0358Dl5)) {
                c2911ak1G.p(c0358Dl5, (Integer) qi11.h(c0358Dl5));
            }
            C0358Dl c0358Dl6 = InterfaceC9657zx0.k;
            if (qi11.a(c0358Dl6)) {
                c2911ak1G.p(c0358Dl6, (Integer) qi11.h(c0358Dl6));
            }
            C3500cy c3500cy = new C3500cy(c2911ak1G, 14);
            if (obj != null) {
                range22 = obj;
            }
            C8540vm c8540vm3 = new C8540vm(size9, w38, range22, c3500cy);
            HashMap map26 = map2;
            map26.put(qi11, c8540vm3);
            map2 = map26;
            arrayList15 = arrayList23;
            list6 = list19;
            map4 = map25;
        }
        List list20 = list6;
        HashMap map27 = map2;
        if (list8 == null || i7 != i6 || list20.size() != list7.size()) {
            map9 = map3;
            break;
        }
        int i30 = 0;
        while (true) {
            if (i30 >= list20.size()) {
                C9124xy c9124xy2 = c6412np2.i;
                if (Build.VERSION.SDK_INT >= 33) {
                    ArrayList<QI2> arrayList24 = new ArrayList(map27.keySet());
                    Iterator it26 = arrayList.iterator();
                    while (it26.hasNext()) {
                        ((C6661ol) it26.next()).f.getClass();
                    }
                    Iterator it27 = arrayList24.iterator();
                    while (it27.hasNext()) {
                        C8540vm c8540vm4 = (C8540vm) map27.get((QI2) it27.next());
                        c8540vm4.getClass();
                        c8540vm4.d.getClass();
                    }
                    long[] jArr2 = (long[]) c9124xy2.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
                    if (jArr2 != null && jArr2.length != 0) {
                        HashSet hashSet4 = new HashSet();
                        for (long j5 : jArr2) {
                            hashSet4.add(Long.valueOf(j5));
                        }
                        HashSet hashSet5 = new HashSet();
                        Iterator it28 = arrayList.iterator();
                        if (it28.hasNext()) {
                            C6661ol c6661ol6 = (C6661ol) it28.next();
                            LQ lq = c6661ol6.f;
                            C0358Dl c0358Dl7 = C3500cy.W;
                            if (lq.a(c0358Dl7) && ((Long) c6661ol6.f.h(c0358Dl7)).longValue() != 0) {
                                z2 = false;
                                z3 = true;
                            } else {
                                z2 = true;
                            }
                            for (QI2 qi12 : arrayList24) {
                                c0358Dl = C3500cy.W;
                                if (!qi12.a(c0358Dl)) {
                                    l = (Long) qi12.h(c0358Dl);
                                    j = 0;
                                    if (l.longValue() == 0) {
                                        if (!z3) {
                                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                        }
                                        z2 = true;
                                    } else {
                                        if (!z2) {
                                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                        }
                                        hashSet5.add(l);
                                        z3 = true;
                                    }
                                } else {
                                    if (!z3) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                    z2 = true;
                                    j = 0;
                                }
                            }
                            if (z2) {
                                it = hashSet5.iterator();
                                do {
                                    if (it.hasNext()) {
                                        it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            c6661ol = (C6661ol) it2.next();
                                            LQ lq2 = c6661ol.f;
                                            c3500cyA2 = AbstractC5065in2.a(lq2, ((Long) lq2.h(C3500cy.W)).longValue());
                                            if (c3500cyA2 != null) {
                                                Range range23 = C8540vm.e;
                                                size = c6661ol.c;
                                                if (size != null) {
                                                    throw new NullPointerException("Null resolution");
                                                }
                                                range3 = C8540vm.e;
                                                if (range3 != null) {
                                                    throw new NullPointerException("Null expectedFrameRateRange");
                                                }
                                                w31 = c6661ol.d;
                                                if (w31 != null) {
                                                    throw new NullPointerException("Null dynamicRange");
                                                }
                                                range4 = c6661ol.g;
                                                if (range4 != null) {
                                                    range3 = range4;
                                                }
                                                C8540vm c8540vm5 = new C8540vm(size, w31, range3, c3500cyA2);
                                                map10 = map3;
                                                map10.put(c6661ol, c8540vm5);
                                            } else {
                                                map10 = map3;
                                            }
                                            map3 = map10;
                                        }
                                        map9 = map3;
                                        for (QI2 qi13 : arrayList24) {
                                            c8540vm = (C8540vm) map27.get(qi13);
                                            LQ lq3 = c8540vm.d;
                                            c3500cyA = AbstractC5065in2.a(lq3, ((Long) lq3.h(C3500cy.W)).longValue());
                                            if (c3500cyA != null) {
                                                C5410k52 c5410k52A = c8540vm.a();
                                                c5410k52A.R = c3500cyA;
                                                map27.put(qi13, c5410k52A.e());
                                            }
                                        }
                                        break;
                                    }
                                } while (hashSet4.contains((Long) it.next()));
                                map9 = map3;
                                i8 = 0;
                                while (i8 < list8.size()) {
                                    List list21 = list8;
                                    j2 = ((C9076xm) list21.get(i8)).c;
                                    if (map8.containsKey(Integer.valueOf(i8))) {
                                        c6661ol2 = (C6661ol) map8.get(Integer.valueOf(i8));
                                        c3500cyA4 = AbstractC5065in2.a(c6661ol2.f, j2);
                                        if (c3500cyA4 != null) {
                                            Range range24 = C8540vm.e;
                                            size2 = c6661ol2.c;
                                            if (size2 != null) {
                                                throw new NullPointerException("Null resolution");
                                            }
                                            range5 = C8540vm.e;
                                            if (range5 != null) {
                                                throw new NullPointerException("Null expectedFrameRateRange");
                                            }
                                            w32 = c6661ol2.d;
                                            if (w32 != null) {
                                                throw new NullPointerException("Null dynamicRange");
                                            }
                                            range6 = c6661ol2.g;
                                            if (range6 != null) {
                                                range5 = range6;
                                            }
                                            map9.put(c6661ol2, new C8540vm(size2, w32, range5, c3500cyA4));
                                        }
                                        map11 = map7;
                                    } else {
                                        map11 = map7;
                                        if (map11.containsKey(Integer.valueOf(i8))) {
                                            throw new AssertionError(str5);
                                        }
                                        qi2 = (QI2) map11.get(Integer.valueOf(i8));
                                        c8540vm2 = (C8540vm) map27.get(qi2);
                                        c3500cyA3 = AbstractC5065in2.a(c8540vm2.d, j2);
                                        if (c3500cyA3 != null) {
                                            C5410k52 c5410k52A2 = c8540vm2.a();
                                            c5410k52A2.R = c3500cyA3;
                                            map27.put(qi2, c5410k52A2.e());
                                        }
                                    }
                                    i8++;
                                    list8 = list21;
                                    map7 = map11;
                                }
                                break;
                                break;
                            }
                            map9 = map3;
                            i8 = 0;
                            while (i8 < list8.size()) {
                                List list22 = list8;
                                j2 = ((C9076xm) list22.get(i8)).c;
                                if (map8.containsKey(Integer.valueOf(i8))) {
                                    c6661ol2 = (C6661ol) map8.get(Integer.valueOf(i8));
                                    c3500cyA4 = AbstractC5065in2.a(c6661ol2.f, j2);
                                    if (c3500cyA4 != null) {
                                        Range range25 = C8540vm.e;
                                        size2 = c6661ol2.c;
                                        if (size2 != null) {
                                            throw new NullPointerException("Null resolution");
                                        }
                                        range5 = C8540vm.e;
                                        if (range5 != null) {
                                            throw new NullPointerException("Null expectedFrameRateRange");
                                        }
                                        w32 = c6661ol2.d;
                                        if (w32 != null) {
                                            throw new NullPointerException("Null dynamicRange");
                                        }
                                        range6 = c6661ol2.g;
                                        if (range6 != null) {
                                            range5 = range6;
                                        }
                                        map9.put(c6661ol2, new C8540vm(size2, w32, range5, c3500cyA4));
                                    }
                                    map11 = map7;
                                } else {
                                    map11 = map7;
                                    if (map11.containsKey(Integer.valueOf(i8))) {
                                        throw new AssertionError(str5);
                                    }
                                    qi2 = (QI2) map11.get(Integer.valueOf(i8));
                                    c8540vm2 = (C8540vm) map27.get(qi2);
                                    c3500cyA3 = AbstractC5065in2.a(c8540vm2.d, j2);
                                    if (c3500cyA3 != null) {
                                        C5410k52 c5410k52A3 = c8540vm2.a();
                                        c5410k52A3.R = c3500cyA3;
                                        map27.put(qi2, c5410k52A3.e());
                                    }
                                }
                                i8++;
                                list8 = list22;
                                map7 = map11;
                            }
                            break;
                            break;
                        }
                        z2 = false;
                        z3 = false;
                        while (r11.hasNext()) {
                            c0358Dl = C3500cy.W;
                            if (!qi12.a(c0358Dl)) {
                                l = (Long) qi12.h(c0358Dl);
                                j = 0;
                                if (l.longValue() == 0) {
                                    if (!z3) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                    z2 = true;
                                } else {
                                    if (!z2) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                    hashSet5.add(l);
                                    z3 = true;
                                }
                            } else {
                                if (!z3) {
                                    throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                }
                                z2 = true;
                                j = 0;
                            }
                        }
                        if (z2) {
                            map9 = map3;
                            i8 = 0;
                            while (i8 < list8.size()) {
                                List list23 = list8;
                                j2 = ((C9076xm) list23.get(i8)).c;
                                if (map8.containsKey(Integer.valueOf(i8))) {
                                    c6661ol2 = (C6661ol) map8.get(Integer.valueOf(i8));
                                    c3500cyA4 = AbstractC5065in2.a(c6661ol2.f, j2);
                                    if (c3500cyA4 != null) {
                                        Range range26 = C8540vm.e;
                                        size2 = c6661ol2.c;
                                        if (size2 != null) {
                                            throw new NullPointerException("Null resolution");
                                        }
                                        range5 = C8540vm.e;
                                        if (range5 != null) {
                                            throw new NullPointerException("Null expectedFrameRateRange");
                                        }
                                        w32 = c6661ol2.d;
                                        if (w32 != null) {
                                            throw new NullPointerException("Null dynamicRange");
                                        }
                                        range6 = c6661ol2.g;
                                        if (range6 != null) {
                                            range5 = range6;
                                        }
                                        map9.put(c6661ol2, new C8540vm(size2, w32, range5, c3500cyA4));
                                    }
                                    map11 = map7;
                                } else {
                                    map11 = map7;
                                    if (map11.containsKey(Integer.valueOf(i8))) {
                                        throw new AssertionError(str5);
                                    }
                                    qi2 = (QI2) map11.get(Integer.valueOf(i8));
                                    c8540vm2 = (C8540vm) map27.get(qi2);
                                    c3500cyA3 = AbstractC5065in2.a(c8540vm2.d, j2);
                                    if (c3500cyA3 != null) {
                                        C5410k52 c5410k52A4 = c8540vm2.a();
                                        c5410k52A4.R = c3500cyA3;
                                        map27.put(qi2, c5410k52A4.e());
                                    }
                                }
                                i8++;
                                list8 = list23;
                                map7 = map11;
                            }
                            break;
                            break;
                        }
                        it = hashSet5.iterator();
                        do {
                            if (it.hasNext()) {
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    c6661ol = (C6661ol) it2.next();
                                    LQ lq4 = c6661ol.f;
                                    c3500cyA2 = AbstractC5065in2.a(lq4, ((Long) lq4.h(C3500cy.W)).longValue());
                                    if (c3500cyA2 != null) {
                                        Range range27 = C8540vm.e;
                                        size = c6661ol.c;
                                        if (size != null) {
                                            throw new NullPointerException("Null resolution");
                                        }
                                        range3 = C8540vm.e;
                                        if (range3 != null) {
                                            throw new NullPointerException("Null expectedFrameRateRange");
                                        }
                                        w31 = c6661ol.d;
                                        if (w31 != null) {
                                            throw new NullPointerException("Null dynamicRange");
                                        }
                                        range4 = c6661ol.g;
                                        if (range4 != null) {
                                            range3 = range4;
                                        }
                                        C8540vm c8540vm6 = new C8540vm(size, w31, range3, c3500cyA2);
                                        map10 = map3;
                                        map10.put(c6661ol, c8540vm6);
                                    } else {
                                        map10 = map3;
                                    }
                                    map3 = map10;
                                }
                                map9 = map3;
                                while (r0.hasNext()) {
                                    c8540vm = (C8540vm) map27.get(qi13);
                                    LQ lq5 = c8540vm.d;
                                    c3500cyA = AbstractC5065in2.a(lq5, ((Long) lq5.h(C3500cy.W)).longValue());
                                    if (c3500cyA != null) {
                                        C5410k52 c5410k52A5 = c8540vm.a();
                                        c5410k52A5.R = c3500cyA;
                                        map27.put(qi13, c5410k52A5.e());
                                    }
                                }
                                break;
                                break;
                            }
                        } while (hashSet4.contains((Long) it.next()));
                        map9 = map3;
                        i8 = 0;
                        while (i8 < list8.size()) {
                            List list24 = list8;
                            j2 = ((C9076xm) list24.get(i8)).c;
                            if (map8.containsKey(Integer.valueOf(i8))) {
                                c6661ol2 = (C6661ol) map8.get(Integer.valueOf(i8));
                                c3500cyA4 = AbstractC5065in2.a(c6661ol2.f, j2);
                                if (c3500cyA4 != null) {
                                    Range range28 = C8540vm.e;
                                    size2 = c6661ol2.c;
                                    if (size2 != null) {
                                        throw new NullPointerException("Null resolution");
                                    }
                                    range5 = C8540vm.e;
                                    if (range5 != null) {
                                        throw new NullPointerException("Null expectedFrameRateRange");
                                    }
                                    w32 = c6661ol2.d;
                                    if (w32 != null) {
                                        throw new NullPointerException("Null dynamicRange");
                                    }
                                    range6 = c6661ol2.g;
                                    if (range6 != null) {
                                        range5 = range6;
                                    }
                                    map9.put(c6661ol2, new C8540vm(size2, w32, range5, c3500cyA4));
                                }
                                map11 = map7;
                            } else {
                                map11 = map7;
                                if (map11.containsKey(Integer.valueOf(i8))) {
                                    throw new AssertionError(str5);
                                }
                                qi2 = (QI2) map11.get(Integer.valueOf(i8));
                                c8540vm2 = (C8540vm) map27.get(qi2);
                                c3500cyA3 = AbstractC5065in2.a(c8540vm2.d, j2);
                                if (c3500cyA3 != null) {
                                    C5410k52 c5410k52A6 = c8540vm2.a();
                                    c5410k52A6.R = c3500cyA3;
                                    map27.put(qi2, c5410k52A6.e());
                                }
                            }
                            i8++;
                            list8 = list24;
                            map7 = map11;
                        }
                        break;
                        break;
                    }
                    map9 = map3;
                    i8 = 0;
                    while (i8 < list8.size()) {
                        List list25 = list8;
                        j2 = ((C9076xm) list25.get(i8)).c;
                        if (map8.containsKey(Integer.valueOf(i8))) {
                            c6661ol2 = (C6661ol) map8.get(Integer.valueOf(i8));
                            c3500cyA4 = AbstractC5065in2.a(c6661ol2.f, j2);
                            if (c3500cyA4 != null) {
                                Range range29 = C8540vm.e;
                                size2 = c6661ol2.c;
                                if (size2 != null) {
                                    throw new NullPointerException("Null resolution");
                                }
                                range5 = C8540vm.e;
                                if (range5 != null) {
                                    throw new NullPointerException("Null expectedFrameRateRange");
                                }
                                w32 = c6661ol2.d;
                                if (w32 != null) {
                                    throw new NullPointerException("Null dynamicRange");
                                }
                                range6 = c6661ol2.g;
                                if (range6 != null) {
                                    range5 = range6;
                                }
                                map9.put(c6661ol2, new C8540vm(size2, w32, range5, c3500cyA4));
                            }
                            map11 = map7;
                        } else {
                            map11 = map7;
                            if (map11.containsKey(Integer.valueOf(i8))) {
                                throw new AssertionError(str5);
                            }
                            qi2 = (QI2) map11.get(Integer.valueOf(i8));
                            c8540vm2 = (C8540vm) map27.get(qi2);
                            c3500cyA3 = AbstractC5065in2.a(c8540vm2.d, j2);
                            if (c3500cyA3 != null) {
                                C5410k52 c5410k52A7 = c8540vm2.a();
                                c5410k52A7.R = c3500cyA3;
                                map27.put(qi2, c5410k52A7.e());
                            }
                        }
                        i8++;
                        list8 = list25;
                        map7 = map11;
                    }
                    break;
                    break;
                }
                map9 = map3;
                i8 = 0;
                while (i8 < list8.size()) {
                    List list26 = list8;
                    j2 = ((C9076xm) list26.get(i8)).c;
                    if (map8.containsKey(Integer.valueOf(i8))) {
                        c6661ol2 = (C6661ol) map8.get(Integer.valueOf(i8));
                        c3500cyA4 = AbstractC5065in2.a(c6661ol2.f, j2);
                        if (c3500cyA4 != null) {
                            Range range210 = C8540vm.e;
                            size2 = c6661ol2.c;
                            if (size2 != null) {
                                throw new NullPointerException("Null resolution");
                            }
                            range5 = C8540vm.e;
                            if (range5 != null) {
                                throw new NullPointerException("Null expectedFrameRateRange");
                            }
                            w32 = c6661ol2.d;
                            if (w32 != null) {
                                throw new NullPointerException("Null dynamicRange");
                            }
                            range6 = c6661ol2.g;
                            if (range6 != null) {
                                range5 = range6;
                            }
                            map9.put(c6661ol2, new C8540vm(size2, w32, range5, c3500cyA4));
                        }
                        map11 = map7;
                    } else {
                        map11 = map7;
                        if (map11.containsKey(Integer.valueOf(i8))) {
                            throw new AssertionError(str5);
                        }
                        qi2 = (QI2) map11.get(Integer.valueOf(i8));
                        c8540vm2 = (C8540vm) map27.get(qi2);
                        c3500cyA3 = AbstractC5065in2.a(c8540vm2.d, j2);
                        if (c3500cyA3 != null) {
                            C5410k52 c5410k52A8 = c8540vm2.a();
                            c5410k52A8.R = c3500cyA3;
                            map27.put(qi2, c5410k52A8.e());
                        }
                    }
                    i8++;
                    list8 = list26;
                    map7 = map11;
                }
                break;
            }
            List list27 = list7;
            if (!((Size) list20.get(i30)).equals(list27.get(i30))) {
                map9 = map3;
                break;
            }
            i30++;
            list7 = list27;
        }
        return new Pair(map27, map9);
    }

    public boolean D(String str) {
        DW1 dw1G = DW1.g(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            boolean z = false;
            if (cursorN.moveToFirst()) {
                z = cursorN.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public void E(C4791hm c4791hm) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", c4791hm.a);
            jSONObject.put("Status", AbstractC0094Ax.C(c4791hm.b));
            jSONObject.put("AuthToken", c4791hm.c);
            jSONObject.put("RefreshToken", c4791hm.d);
            jSONObject.put("TokenCreationEpochInSecs", c4791hm.f);
            jSONObject.put("ExpiresInSecs", c4791hm.e);
            jSONObject.put("FisError", c4791hm.g);
            C1678Qd0 c1678Qd0 = (C1678Qd0) this.Q;
            c1678Qd0.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", c1678Qd0.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(x())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public C8795wi3 F(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = (Context) this.P;
        boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        if (z && !z2) {
            return t(context, intent, z2);
        }
        CallableC7155qc0 callableC7155qc0 = new CallableC7155qc0(context, intent, 0);
        ExecutorC6112mi executorC6112mi = (ExecutorC6112mi) this.Q;
        return W83.f(executorC6112mi, callableC7155qc0).e(executorC6112mi, new InterfaceC4442gU() { // from class: rc0
            @Override // defpackage.InterfaceC4442gU
            public final Object k(C8795wi3 c8795wi3) {
                if (((Integer) c8795wi3.g()).intValue() != 402) {
                    return c8795wi3;
                }
                return NY.t(context, intent, z2).d(new ExecutorC6112mi(1), new C5407k5(13));
            }
        });
    }

    public C4791hm G() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(x());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = AbstractC0094Ax.D(5)[iOptInt];
        if (i2 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        Long lValueOf = Long.valueOf(jOptLong);
        Long lValueOf2 = Long.valueOf(jOptLong2);
        String str = i2 == 0 ? " registrationStatus" : "";
        if (str.isEmpty()) {
            return new C4791hm(i2, lValueOf2.longValue(), lValueOf.longValue(), strOptString, strOptString2, strOptString3, strOptString4);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public C1504Ol2 H(C3382cW2 c3382cW2) {
        C1504Ol2 c1504Ol2;
        synchronized (this.P) {
            c1504Ol2 = (C1504Ol2) ((LinkedHashMap) this.Q).remove(c3382cW2);
        }
        return c1504Ol2;
    }

    public List I(String str) {
        List listQ0;
        synchronized (this.P) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.Q;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (AbstractC2894ag3.b(((C3382cW2) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.Q).remove((C3382cW2) it.next());
                }
                listQ0 = AbstractC6552oM.q0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listQ0;
    }

    public void J(C6775pA2 c6775pA2, AA2 aa2) {
        SA2 sa2C = ((E40) this.Q).c();
        SA2 sa2 = c6775pA2.c;
        boolean z = true;
        boolean z2 = !AbstractC2894ag3.b(sa2, sa2C);
        C0950Jd c0950Jd = ((C6775pA2) this.P).a;
        C0950Jd c0950Jd2 = c6775pA2.a;
        boolean zB = AbstractC2894ag3.b(c0950Jd, c0950Jd2);
        boolean z3 = false;
        long j = c6775pA2.b;
        if (!zB) {
            this.Q = new E40(c0950Jd2, j);
        } else if (SA2.a(((C6775pA2) this.P).b, j)) {
            z = false;
        } else {
            ((E40) this.Q).f(SA2.e(j), SA2.d(j));
            z3 = true;
            z = false;
        }
        if (sa2 == null) {
            E40 e40 = (E40) this.Q;
            e40.d = -1;
            e40.e = -1;
        } else {
            long j2 = sa2.a;
            if (!SA2.b(j2)) {
                ((E40) this.Q).e(SA2.e(j2), SA2.d(j2));
            }
        }
        if (z || (!z3 && z2)) {
            E40 e41 = (E40) this.Q;
            e41.d = -1;
            e41.e = -1;
            c6775pA2 = C6775pA2.a(c6775pA2, null, 0L, 3);
        }
        C6775pA2 c6775pA3 = (C6775pA2) this.P;
        this.P = c6775pA2;
        if (aa2 != null) {
            aa2.a(c6775pA3, c6775pA2);
        }
    }

    public void K(C3479cs2 c3479cs2) {
        B().edit().putLong("last_line_ms", c3479cs2.a).putLong("conversation_start_ms", c3479cs2.b).putLong("gap_before_ms", c3479cs2.c).putLong("usual_ms", c3479cs2.d).putInt("conversations", c3479cs2.e).apply();
    }

    public C1504Ol2 L(C3382cW2 c3382cW2) {
        C1504Ol2 c1504Ol2;
        synchronized (this.P) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.Q;
                Object c1504Ol3 = linkedHashMap.get(c3382cW2);
                if (c1504Ol3 == null) {
                    c1504Ol3 = new C1504Ol2(c3382cW2);
                    linkedHashMap.put(c3382cW2, c1504Ol3);
                }
                c1504Ol2 = (C1504Ol2) c1504Ol3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1504Ol2;
    }

    public void M(C9425z43 c9425z43) {
        if (((HashMap) this.Q) == null) {
            this.Q = new HashMap();
        }
        ((HashMap) this.Q).put(M43.class, c9425z43);
    }

    @Override // defpackage.InterfaceC1654Px0
    public int a() {
        return ((InterfaceC1654Px0) this.P).a();
    }

    @Override // defpackage.InterfaceC1654Px0
    public int b() {
        return ((InterfaceC1654Px0) this.P).b();
    }

    @Override // defpackage.InterfaceC1654Px0
    public Surface c() {
        return ((InterfaceC1654Px0) this.P).c();
    }

    @Override // defpackage.InterfaceC1654Px0
    public void close() {
        ((InterfaceC1654Px0) this.P).close();
    }

    @Override // defpackage.InterfaceC2319Wh1
    public InterfaceC2799aK2 d() {
        return (C0952Jd1) this.Q;
    }

    @Override // defpackage.InterfaceC2319Wh1
    public String e() {
        return ((C4606h50) this.P).Q;
    }

    @Override // defpackage.InterfaceC2585Yw
    public void f(IOException iOException) {
        ((C7098qO1) this.P).d(iOException, null);
    }

    @Override // defpackage.InterfaceC5336jo2
    public void g(C5069io2 c5069io2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.Q;
        linkedHashMap.clear();
        Iterator it = c5069io2.O.iterator();
        while (it.hasNext()) {
            Object objB = ((RJ0) this.P).b(it.next());
            Integer num = (Integer) linkedHashMap.get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public InterfaceC1446Nx0 h() {
        return v(((InterfaceC1654Px0) this.P).h());
    }

    @Override // defpackage.InterfaceC2585Yw
    public void i(GU1 gu1) {
        String strSubstring;
        Z70 z70 = gu1.a0;
        int i = 1;
        try {
            ((C7098qO1) this.P).b(gu1, z70);
            C4420gO1 c4420gO1 = (C4420gO1) z70.d;
            if (!(!c4420gO1.Y)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c4420gO1.Y = true;
            c4420gO1.T.j();
            C5490kO1 c5490kO1H = ((InterfaceC2747a80) z70.g).h();
            Socket socket = c5490kO1H.d;
            C3349cO1 c3349cO1 = c5490kO1H.h;
            C3082bO1 c3082bO1 = c5490kO1H.i;
            int i2 = 0;
            socket.setSoTimeout(0);
            c5490kO1H.k();
            C5222jO1 c5222jO1 = new C5222jO1(c3349cO1, c3082bO1, z70);
            C2558Yp0 c2558Yp0 = gu1.T;
            int size = c2558Yp0.size();
            int i3 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            Integer numJ = null;
            Integer numJ2 = null;
            while (i3 < size) {
                if (AbstractC8011tn2.n(c2558Yp0.e(i3), "Sec-WebSocket-Extensions")) {
                    String strH = c2558Yp0.h(i3);
                    int i4 = i2;
                    while (i4 < strH.length()) {
                        int iH = AbstractC5471kJ2.h(strH, ',', i4, i2, 4);
                        char c = ';';
                        int iG = AbstractC5471kJ2.g(strH, ';', i4, iH);
                        String strZ = AbstractC5471kJ2.z(i4, strH, iG);
                        int i5 = iG + i;
                        if (strZ.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            i4 = i5;
                            while (i4 < iH) {
                                int iG2 = AbstractC5471kJ2.g(strH, c, i4, iH);
                                int iG3 = AbstractC5471kJ2.g(strH, '=', i4, iG2);
                                String strZ2 = AbstractC5471kJ2.z(i4, strH, iG3);
                                if (iG3 < iG2) {
                                    String strZ3 = AbstractC5471kJ2.z(iG3 + 1, strH, iG2);
                                    c2558Yp0 = c2558Yp0;
                                    strSubstring = (strZ3.length() >= 2 && AbstractC5868ln2.g0(strZ3, "\"") && AbstractC5868ln2.D(strZ3, "\"")) ? strZ3.substring(1, strZ3.length() - 1) : strZ3;
                                } else {
                                    c2558Yp0 = c2558Yp0;
                                    strSubstring = null;
                                }
                                i4 = iG2 + 1;
                                if (strZ2.equalsIgnoreCase("client_max_window_bits")) {
                                    if (numJ != null) {
                                        z4 = true;
                                    }
                                    numJ = strSubstring != null ? AbstractC7743sn2.j(10, strSubstring) : null;
                                    if (numJ == null) {
                                        c2558Yp0 = c2558Yp0;
                                        c = ';';
                                        z4 = true;
                                    } else {
                                        c = ';';
                                    }
                                } else if (strZ2.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (strSubstring != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                    c = ';';
                                } else {
                                    if (strZ2.equalsIgnoreCase("server_max_window_bits")) {
                                        if (numJ2 != null) {
                                            z4 = true;
                                        }
                                        numJ2 = strSubstring != null ? AbstractC7743sn2.j(10, strSubstring) : null;
                                        if (numJ2 != null) {
                                            c = ';';
                                        }
                                    } else if (strZ2.equalsIgnoreCase("server_no_context_takeover")) {
                                        if (z3) {
                                            z4 = true;
                                        }
                                        if (strSubstring != null) {
                                            z4 = true;
                                        }
                                        c2558Yp0 = c2558Yp0;
                                        c = ';';
                                        z3 = true;
                                    }
                                    c2558Yp0 = c2558Yp0;
                                    c = ';';
                                    z4 = true;
                                }
                            }
                            i = 1;
                            i2 = 0;
                            z = true;
                        } else {
                            i4 = i5;
                            i = 1;
                            i2 = 0;
                            z4 = true;
                        }
                    }
                }
                i3++;
                c2558Yp0 = c2558Yp0;
                i = 1;
                i2 = 0;
            }
            ((C7098qO1) this.P).d = new IS2(z, numJ, z2, numJ2, z3, z4);
            if (z4 || numJ != null || (numJ2 != null && !new ZB0(8, 15, 1).e(numJ2.intValue()))) {
                C7098qO1 c7098qO1 = (C7098qO1) this.P;
                synchronized (c7098qO1) {
                    c7098qO1.o.clear();
                    c7098qO1.c(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                ((C7098qO1) this.P).e(AbstractC5471kJ2.g + " WebSocket " + ((LT1) this.Q).a.f(), c5222jO1);
                C7098qO1 c7098qO2 = (C7098qO1) this.P;
                c7098qO2.a.j(c7098qO2);
                ((C7098qO1) this.P).f();
            } catch (Exception e) {
                ((C7098qO1) this.P).d(e, null);
            }
        } catch (IOException e2) {
            ((C7098qO1) this.P).d(e2, gu1);
            AbstractC5471kJ2.d(gu1);
            if (z70 != null) {
                z70.a(true, true, null);
            }
        }
    }

    @Override // defpackage.InterfaceC8896x60
    public InterfaceC9164y60 j(int i) {
        InterfaceC8896x60 interfaceC8896x60 = (InterfaceC8896x60) this.P;
        InterfaceC9164y60 interfaceC9164y60E = null;
        if (!interfaceC8896x60.o(i)) {
            return null;
        }
        InterfaceC9164y60 interfaceC9164y60J = interfaceC8896x60.j(i);
        AW2 aw2 = (AW2) this.Q;
        if (!(!((ArrayList) aw2.P).isEmpty())) {
            return interfaceC9164y60J;
        }
        if (interfaceC9164y60J != null) {
            if (!((ArrayList) aw2.P).isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (C0878Il c0878Il : interfaceC9164y60J.c()) {
                    if (((Set) aw2.Q).contains(new Size(c0878Il.e, c0878Il.f))) {
                        arrayList.add(c0878Il);
                    }
                }
                if (!arrayList.isEmpty()) {
                    interfaceC9164y60E = C0774Hl.e(interfaceC9164y60J.d(), interfaceC9164y60J.a(), arrayList, interfaceC9164y60J.b());
                }
            } else {
                interfaceC9164y60E = interfaceC9164y60J;
            }
        }
        return interfaceC9164y60E;
    }

    @Override // defpackage.InterfaceC1654Px0
    public int k() {
        return ((InterfaceC1654Px0) this.P).k();
    }

    @Override // defpackage.InterfaceC1654Px0
    public void l() {
        ((InterfaceC1654Px0) this.P).l();
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        ((Map) ((RA0) this.Q).Q).remove((C2272Vv2) this.P);
    }

    @Override // defpackage.InterfaceC1654Px0
    public void n(InterfaceC1550Ox0 interfaceC1550Ox0, Executor executor) {
        ((InterfaceC1654Px0) this.P).n(new C1445Nx(6, this, interfaceC1550Ox0), executor);
    }

    @Override // defpackage.InterfaceC8896x60
    public boolean o(int i) {
        InterfaceC8896x60 interfaceC8896x60 = (InterfaceC8896x60) this.P;
        if (!interfaceC8896x60.o(i)) {
            return false;
        }
        AW2 aw2 = (AW2) this.Q;
        if (!(!((ArrayList) aw2.P).isEmpty())) {
            return true;
        }
        InterfaceC9164y60 interfaceC9164y60J = interfaceC8896x60.j(i);
        if (interfaceC9164y60J == null) {
            return false;
        }
        if (!(!((ArrayList) aw2.P).isEmpty())) {
            return !interfaceC9164y60J.c().isEmpty();
        }
        for (C0878Il c0878Il : interfaceC9164y60J.c()) {
            if (((Set) aw2.Q).contains(new Size(c0878Il.e, c0878Il.f))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC5336jo2
    public boolean p(Object obj, Object obj2) {
        RJ0 rj0 = (RJ0) this.P;
        return AbstractC2894ag3.b(rj0.b(obj), rj0.b(obj2));
    }

    @Override // defpackage.InterfaceC1654Px0
    public int q() {
        return ((InterfaceC1654Px0) this.P).q();
    }

    @Override // defpackage.InterfaceC1654Px0
    public InterfaceC1446Nx0 r() {
        return v(((InterfaceC1654Px0) this.P).r());
    }

    public C6775pA2 s(List list) {
        InterfaceC9154y40 interfaceC9154y40;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            interfaceC9154y40 = null;
            while (i < size) {
                try {
                    InterfaceC9154y40 interfaceC9154y41 = (InterfaceC9154y40) list.get(i);
                    try {
                        interfaceC9154y41.a((E40) this.Q);
                        i++;
                        interfaceC9154y40 = interfaceC9154y41;
                    } catch (Exception e2) {
                        e = e2;
                        interfaceC9154y40 = interfaceC9154y41;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((C5294jf0) ((E40) this.Q).f).e());
                        sb2.append(", composition=");
                        sb2.append(((E40) this.Q).c());
                        sb2.append(", selection=");
                        E40 e40 = (E40) this.Q;
                        sb2.append((Object) SA2.g(Pa3.b(e40.b, e40.c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        AbstractC6552oM.P(list, sb, "\n", new C1(26, interfaceC9154y40, this), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            E40 e41 = (E40) this.Q;
            e41.getClass();
            C0950Jd c0950Jd = new C0950Jd(6, ((C5294jf0) e41.f).toString(), null);
            E40 e42 = (E40) this.Q;
            long jB = Pa3.b(e42.b, e42.c);
            SA2 sa2 = SA2.f(((C6775pA2) this.P).b) ? null : new SA2(jB);
            C6775pA2 c6775pA2 = new C6775pA2(c0950Jd, sa2 != null ? sa2.a : Pa3.b(SA2.d(jB), SA2.e(jB)), ((E40) this.Q).c());
            this.P = c6775pA2;
            return c6775pA2;
        } catch (Exception e4) {
            interfaceC9154y40 = null;
            e = e4;
        }
    }

    public String toString() {
        switch (this.O) {
            case 20:
                return "Bounds{lower=" + ((YA0) this.P) + " upper=" + ((YA0) this.Q) + "}";
            default:
                return super.toString();
        }
    }

    public C8494vc0 u() {
        return new C8494vc0((String) this.P, ((HashMap) this.Q) == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap((HashMap) this.Q)));
    }

    public D52 v(InterfaceC1446Nx0 interfaceC1446Nx0) {
        Object obj = null;
        if (interfaceC1446Nx0 == null) {
            return null;
        }
        Re3.f("Pending request should not be null", ((C8157uL1) this.Q) != null);
        C8157uL1 c8157uL1 = (C8157uL1) this.Q;
        Pair pair = new Pair(c8157uL1.g, c8157uL1.h.get(0));
        C2464Xr2 c2464Xr2 = C2464Xr2.b;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        C2464Xr2 c2464Xr3 = new C2464Xr2(arrayMap);
        this.Q = null;
        return new D52(interfaceC1446Nx0, new Size(interfaceC1446Nx0.b(), interfaceC1446Nx0.a()), new C6177my(new N7(obj, interfaceC1446Nx0.p().d(), c2464Xr3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public ArrayList w() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        LS1 ls1 = (LS1) this.Q;
        ls1.getClass();
        Context context = (Context) this.P;
        Class cls = (Class) ls1.O;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Objects.toString(cls);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new DN((String) it.next(), 0));
        }
        return arrayList2;
    }

    public File x() {
        if (((File) this.P) == null) {
            synchronized (this) {
                try {
                    if (((File) this.P) == null) {
                        C1678Qd0 c1678Qd0 = (C1678Qd0) this.Q;
                        c1678Qd0.a();
                        this.P = new File(c1678Qd0.a.getFilesDir(), "PersistedInstallation." + ((C1678Qd0) this.Q).c() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.P;
    }

    public ArrayList y(String str) {
        DW1 dw1G = DW1.g(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            return arrayList;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public int z() {
        Integer num = (Integer) this.P;
        if (num == null) {
            return 1;
        }
        if (num.intValue() == 401) {
            return 2;
        }
        if (num.intValue() == 403) {
            return 3;
        }
        if (num.intValue() == 404 || num.intValue() == 410) {
            return 4;
        }
        if (num.intValue() == 429) {
            return 5;
        }
        if (num.intValue() == 400 || num.intValue() == 422) {
            return 6;
        }
        return new ZB0(500, 599, 1).e(num.intValue()) ? 7 : 8;
    }

    public NY(RA0 ra0, C2272Vv2 c2272Vv2) {
        this.O = 21;
        this.Q = ra0;
        this.P = c2272Vv2;
    }

    public NY(IBinder iBinder) throws RemoteException {
        this.O = 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.P = new Messenger(iBinder);
            this.Q = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.Q = new O23(iBinder);
            this.P = null;
        } else {
            "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
            throw new RemoteException();
        }
    }

    public NY(String str, C9550zY2 c9550zY2, Rg3 rg3) {
        this.O = 2;
        this.Q = str;
        this.P = c9550zY2;
    }

    public NY(WorkDatabase workDatabase) {
        this.O = 0;
        this.P = workDatabase;
        this.Q = new MY(workDatabase, 0);
    }

    public NY(InterfaceC8896x60 interfaceC8896x60, KA ka) {
        this.O = 16;
        this.P = interfaceC8896x60;
        this.Q = new AW2(ka.e(PL1.class));
    }

    public NY(C8324uz c8324uz) {
        this.O = 5;
        this.P = c8324uz;
        C1807Rj1 c1807Rj1 = new C1807Rj1();
        this.Q = c1807Rj1;
        c1807Rj1.i(new C9072xl(5, null));
    }

    public NY(Context context, int i) {
        this.O = i;
        switch (i) {
            case 9:
                this.P = context;
                this.Q = new C3208br2(new C8864x(this, 27));
                break;
            default:
                this.P = context;
                this.Q = new ExecutorC6112mi(1);
                break;
        }
    }

    public NY(C7416rb c7416rb) {
        this.O = 13;
        this.P = c7416rb;
    }

    public NY(Context context, Object obj, LinkedHashSet linkedHashSet) {
        C5913lz c5913lzA;
        this.O = 4;
        Rg3 rg3 = new Rg3(21);
        this.P = new HashMap();
        this.Q = rg3;
        if (obj instanceof C5913lz) {
            c5913lzA = (C5913lz) obj;
        } else {
            c5913lzA = C5913lz.a(context, AbstractC9264yU0.D());
        }
        context.getClass();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((HashMap) this.P).put(str, new C6412np2(context, str, c5913lzA, (Rg3) this.Q));
        }
    }

    public NY(C1678Qd0 c1678Qd0) {
        this.O = 14;
        this.Q = c1678Qd0;
    }

    public NY(String str) {
        this.O = 8;
        this.Q = null;
        this.P = str;
    }

    public NY(RJ0 rj0) {
        this.O = 11;
        this.P = rj0;
        this.Q = new LinkedHashMap();
    }

    public NY(int i) {
        this.O = i;
        switch (i) {
            case TYPE_SINT32_VALUE:
                this.P = new Object();
                this.Q = new LinkedHashMap();
                break;
            case com.google.crypto.tink.subtle.Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P = new C8128uE0();
                this.Q = new C9369ys0(16);
                break;
        }
    }
}
