package defpackage;

import android.content.Context;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class TR implements Oc3 {
    public static final C1799Rh1 f = new C1799Rh1(24);
    public static volatile TR g;
    public boolean a;
    public Object b;
    public Object c = PU0.a(0.0f);
    public Object d = new ArrayList();
    public Object e;

    public TR(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.a = z;
        this.b = interfaceC0035Ai0;
    }

    @Override // defpackage.Oc3
    public ArrayList a(NA0 na0) throws C5038ih1 {
        C9326yh3[] c9326yh3ArrH;
        if (((SZ2) this.e) == null) {
            c();
        }
        SZ2 sz2 = (SZ2) this.e;
        if (sz2 == null) {
            throw new C5038ih1("Error initializing the legacy barcode scanner.", 14);
        }
        C3513d03 c3513d03 = new C3513d03(na0.c, na0.d, 0, AbstractC2734a52.b(na0.e), 0L);
        try {
            int i = na0.f;
            if (i == -1) {
                BinderC9626zp1 binderC9626zp1 = new BinderC9626zp1(na0.a);
                Parcel parcelC = sz2.c();
                int i2 = N13.a;
                parcelC.writeStrongBinder(binderC9626zp1);
                parcelC.writeInt(1);
                c3513d03.writeToParcel(parcelC, 0);
                Parcel parcelF = sz2.f(parcelC, 2);
                C9326yh3[] c9326yh3Arr = (C9326yh3[]) parcelF.createTypedArray(C9326yh3.CREATOR);
                parcelF.recycle();
                c9326yh3ArrH = c9326yh3Arr;
            } else if (i == 17) {
                c9326yh3ArrH = sz2.h(new BinderC9626zp1(null), c3513d03);
            } else if (i == 35) {
                Image.Plane[] planeArrA = na0.a();
                Je3.h(planeArrA);
                c3513d03.O = planeArrA[0].getRowStride();
                c9326yh3ArrH = sz2.h(new BinderC9626zp1(planeArrA[0].getBuffer()), c3513d03);
            } else {
                if (i != 842094169) {
                    throw new C5038ih1("Unsupported image format: " + na0.f, 3);
                }
                c9326yh3ArrH = sz2.h(new BinderC9626zp1(AbstractC3692df3.b(na0)), c3513d03);
            }
            ArrayList arrayList = new ArrayList();
            for (C9326yh3 c9326yh3 : c9326yh3ArrH) {
                arrayList.add(new C1929So(new C1563Pa1(c9326yh3, 25)));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new C5038ih1("Failed to detect with legacy barcode detector", e);
        }
    }

    @Override // defpackage.Oc3
    public void b() {
        SZ2 sz2 = (SZ2) this.e;
        if (sz2 != null) {
            try {
                sz2.g(sz2.c(), 3);
            } catch (RemoteException unused) {
            }
            this.e = null;
        }
    }

    @Override // defpackage.Oc3
    public boolean c() throws C5038ih1 {
        InterfaceC2710a03 uz2;
        Context context = (Context) this.b;
        if (((SZ2) this.e) != null) {
            return false;
        }
        try {
            IBinder iBinderB = C4869i40.c(context, C4869i40.b, "com.google.android.gms.vision.dynamite").b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
            int i = YZ2.b;
            if (iBinderB == null) {
                uz2 = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                uz2 = iInterfaceQueryLocalInterface instanceof InterfaceC2710a03 ? (InterfaceC2710a03) iInterfaceQueryLocalInterface : new UZ2(iBinderB, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", 2);
            }
            SZ2 sz2H = ((UZ2) uz2).h(new BinderC9626zp1(context), (MZ2) this.c);
            this.e = sz2H;
            Ei3 ei3 = (Ei3) this.d;
            if (sz2H == null && !this.a) {
                C7958tc0[] c7958tc0Arr = AbstractC6435nv1.a;
                C9554zZ2 c9554zZ2 = IZ2.P;
                Object[] objArr = {"barcode"};
                Vg3.d(objArr, 1);
                AbstractC6435nv1.a(context, new ZZ2(objArr, 1));
                this.a = true;
                I03.b(ei3, Uf3.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5038ih1("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            I03.b(ei3, Uf3.NO_ERROR);
            return false;
        } catch (RemoteException e) {
            throw new C5038ih1("Failed to create legacy barcode detector.", e);
        } catch (C4065f40 e2) {
            throw new C5038ih1("Failed to load deprecated vision dynamite module.", e2);
        }
    }

    public UR d(FC0 fc0, String str, boolean z, boolean z2, String str2) throws Throwable {
        Long lValueOf;
        Object nu1;
        synchronized (this.d) {
            try {
                List listM = m();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listM.iterator();
                Object obj = null;
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((UR) it.next()).a);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((UR) it.next()).a);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
                long j = jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1;
                String string = AbstractC5868ln2.s0(str).toString();
                String strQ = "";
                if (string.length() != 0) {
                    try {
                        strQ = AbstractC6552oM.Q(AbstractC0450Ei.M(8, MessageDigest.getInstance("SHA-256").digest(string.getBytes(SD.a))), "", null, null, DG.t0, 30);
                    } catch (Exception unused) {
                    }
                }
                try {
                    nu1 = Settings.Secure.getString(((Context) this.b).getContentResolver(), "android_id");
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (!(nu1 instanceof NU1)) {
                    obj = nu1;
                }
                String str3 = (String) obj;
                try {
                    UR ur = new UR(j, strQ, str3 == null ? "unknown" : str3, fc0.a(), jCurrentTimeMillis, 1, z, z2, str2);
                    listM.add(ur);
                    while (listM.size() > 200) {
                        listM.remove(0);
                    }
                    p(listM);
                    return ur;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    public boolean e(float f2, float f3, boolean z) {
        ViewParent viewParentK;
        if (!this.a || (viewParentK = k(0)) == null) {
            return false;
        }
        try {
            return AbstractC4681hM2.a(viewParentK, (View) this.d, f2, f3, z);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParentK);
            return false;
        }
    }

    public boolean f(float f2, float f3) {
        ViewParent viewParentK;
        if (!this.a || (viewParentK = k(0)) == null) {
            return false;
        }
        try {
            return AbstractC4681hM2.b(viewParentK, (View) this.d, f2, f3);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParentK);
            return false;
        }
    }

    public boolean g(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent viewParentK;
        int i4;
        int i5;
        if (!this.a || (viewParentK = k(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = (View) this.d;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            iArr = (int[]) this.e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParentK instanceof InterfaceC2923an1) {
            ((InterfaceC2923an1) viewParentK).h(i, i2, i3, iArr);
        } else if (i3 == 0) {
            try {
                AbstractC4681hM2.c(viewParentK, view, i, i2, iArr);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentK);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public void h(int i, int i2, int i3, int[] iArr) {
        i(0, i, 0, i2, null, i3, iArr);
    }

    public boolean i(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentK;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.a || (viewParentK = k(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = (View) this.d;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            int[] iArr4 = (int[]) this.e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        boolean z = viewParentK instanceof InterfaceC3191bn1;
        View view2 = (View) this.d;
        if (z) {
            ((InterfaceC3191bn1) viewParentK).f(view2, i, i2, i3, i4, i5, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i3;
            iArr3[1] = iArr3[1] + i4;
            if (viewParentK instanceof InterfaceC2923an1) {
                ((InterfaceC2923an1) viewParentK).g(view2, i, i2, i3, i4, i5);
            } else if (i5 == 0) {
                try {
                    AbstractC4681hM2.d(viewParentK, view2, i, i2, i3, i4);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentK);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public void j(InterfaceC2990b30 interfaceC2990b30, float f2, long j) {
        float fFloatValue = ((Number) ((C2505Yc) this.c).d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = C8427vM.b(fFloatValue, j);
            if (!this.a) {
                interfaceC2990b30.G(jB, f2, (120 & 4) != 0 ? interfaceC2990b30.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                return;
            }
            float fD = C2088Ub2.d(interfaceC2990b30.d());
            float fB = C2088Ub2.b(interfaceC2990b30.d());
            C7398rW2 c7398rW2H = interfaceC2990b30.H();
            long jC = c7398rW2H.C();
            c7398rW2H.t().o();
            try {
                ((LW1) c7398rW2H.P).w(0.0f, 0.0f, fD, fB, 1);
                interfaceC2990b30.G(jB, f2, (120 & 4) != 0 ? interfaceC2990b30.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
            } finally {
                AbstractC3708dj.p(c7398rW2H, jC);
            }
        }
    }

    public ViewParent k(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    public void l(InterfaceC5173jC0 interfaceC5173jC0, WU wu) {
        float f2;
        boolean z = interfaceC5173jC0 instanceof C7493rs0;
        ArrayList arrayList = (ArrayList) this.d;
        if (z) {
            arrayList.add(interfaceC5173jC0);
        } else if (interfaceC5173jC0 instanceof C7761ss0) {
            arrayList.remove(((C7761ss0) interfaceC5173jC0).a);
        } else if (interfaceC5173jC0 instanceof C7170qf0) {
            arrayList.add(interfaceC5173jC0);
        } else if (interfaceC5173jC0 instanceof C7437rf0) {
            arrayList.remove(((C7437rf0) interfaceC5173jC0).a);
        } else if (interfaceC5173jC0 instanceof J20) {
            arrayList.add(interfaceC5173jC0);
        } else if (interfaceC5173jC0 instanceof K20) {
            arrayList.remove(((K20) interfaceC5173jC0).a);
        } else if (!(interfaceC5173jC0 instanceof I20)) {
            return;
        } else {
            arrayList.remove(((I20) interfaceC5173jC0).a);
        }
        InterfaceC5173jC0 interfaceC5173jC1 = (InterfaceC5173jC0) AbstractC6552oM.S(arrayList);
        if (AbstractC2894ag3.b((InterfaceC5173jC0) this.e, interfaceC5173jC1)) {
            return;
        }
        if (interfaceC5173jC1 != null) {
            OV1 ov1 = (OV1) ((InterfaceC0035Ai0) this.b).a();
            if (z) {
                f2 = ov1.c;
            } else if (interfaceC5173jC0 instanceof C7170qf0) {
                f2 = ov1.b;
            } else {
                f2 = interfaceC5173jC0 instanceof J20 ? ov1.a : 0.0f;
            }
            RF2 rf2 = AbstractC3916eW1.a;
            boolean z2 = interfaceC5173jC1 instanceof C7493rs0;
            RF2 rf3 = AbstractC3916eW1.a;
            if (!z2 && ((interfaceC5173jC1 instanceof C7170qf0) || (interfaceC5173jC1 instanceof J20))) {
                rf3 = new RF2(45, AbstractC6207n40.d, 2);
            }
            AbstractC5030if3.f(wu, null, 0, new C2920am2(this, f2, rf3, null), 3);
        } else {
            InterfaceC5173jC0 interfaceC5173jC2 = (InterfaceC5173jC0) this.e;
            RF2 rf4 = AbstractC3916eW1.a;
            boolean z3 = interfaceC5173jC2 instanceof C7493rs0;
            RF2 rf5 = AbstractC3916eW1.a;
            if (!z3 && !(interfaceC5173jC2 instanceof C7170qf0) && (interfaceC5173jC2 instanceof J20)) {
                rf5 = new RF2(150, AbstractC6207n40.d, 2);
            }
            AbstractC5030if3.f(wu, null, 0, new C3188bm2(this, rf5, null), 3);
        }
        this.e = interfaceC5173jC1;
    }

    public List m() {
        HashSet hashSet;
        List list = (List) this.e;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        try {
            C3440cj c3440cjB = X53.b((File) this.c, DG.s0);
            this.a = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str != null) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String strOptString = jSONObject.optString("event");
                    if (!AbstractC8011tn2.o(strOptString)) {
                        arrayList.add(new UR(jSONObject.optLong("id", System.currentTimeMillis() + ((long) i2)), jSONObject.optString("user_id"), jSONObject.optString("device_id"), jSONObject.optString("intimacy_level"), jSONObject.optLong("opted_in_at"), jSONObject.optInt("terms_version"), jSONObject.optBoolean("age_declared_18_plus"), jSONObject.optBoolean("payment_verified"), strOptString));
                    }
                }
            }
        } catch (Exception unused) {
        }
        HashSet hashSet2 = new HashSet(arrayList.size());
        long j = 0;
        boolean z = false;
        for (int size = arrayList.size(); i < size; size = size) {
            UR ur = (UR) arrayList.get(i);
            if (hashSet2.add(Long.valueOf(ur.a))) {
                long j2 = ur.a;
                if (j2 > j) {
                    j = j2;
                }
                hashSet = hashSet2;
            } else {
                j++;
                arrayList.set(i, new UR(j, ur.b, ur.c, ur.d, ur.e, ur.f, ur.g, ur.h, ur.i));
                hashSet = hashSet2;
                hashSet.add(Long.valueOf(j));
                z = true;
            }
            i++;
            hashSet2 = hashSet;
        }
        this.e = arrayList;
        if (z) {
            p(arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int n(YJ1 yj1, PJ1 pj1, boolean z) {
        int i;
        byte b;
        C7398rW2 c7398rW2;
        int i2;
        C2250Vq0 c2250Vq0 = (C2250Vq0) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            C7416rb c7416rbE = ((RF0) this.d).E(yj1, pj1);
            C9252yR0 c9252yR0 = (C9252yR0) c7416rbE.Q;
            int iE = c9252yR0.e();
            while (true) {
                if (i >= iE) {
                    b = true;
                    break;
                }
                C9489zJ1 c9489zJ1 = (C9489zJ1) c9252yR0.f(i);
                i = (c9489zJ1.d || c9489zJ1.h) ? 0 : i + 1;
                b = false;
                break;
            }
            int iE2 = c9252yR0.e();
            int i3 = 0;
            while (true) {
                c7398rW2 = (C7398rW2) this.c;
                if (i3 >= iE2) {
                    break;
                }
                C9489zJ1 c9489zJ2 = (C9489zJ1) c9252yR0.f(i3);
                if (b != false || AbstractC7158qc3.c(c9489zJ2)) {
                    ((HI0) this.b).w(c9489zJ2.c, (C2250Vq0) this.e, AbstractC9301yc3.f(c9489zJ2.i, 1), true);
                    if (!c2250Vq0.isEmpty()) {
                        c7398rW2.c(c9489zJ2.a, c2250Vq0, AbstractC7158qc3.c(c9489zJ2));
                        c2250Vq0.clear();
                    }
                }
                i3++;
            }
            ((C0282Cs) c7398rW2.Q).d();
            boolean zM = c7398rW2.m(c7416rbE, z);
            if (!c7416rbE.P) {
                int iE3 = c9252yR0.e();
                for (int i4 = 0; i4 < iE3; i4++) {
                    C9489zJ1 c9489zJ3 = (C9489zJ1) c9252yR0.f(i4);
                    if ((!C1935Sp1.c(AbstractC7158qc3.l(c9489zJ3, true), 0L)) && c9489zJ3.b()) {
                        i2 = 2;
                        int i5 = (zM ? 1 : 0) | i2;
                        this.a = false;
                        return i5;
                    }
                }
            }
            i2 = 0;
            int i6 = (zM ? 1 : 0) | i2;
            this.a = false;
            return i6;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }

    public void o() {
        if (this.a) {
            return;
        }
        C9252yR0 c9252yR0 = (C9252yR0) ((RF0) this.d).P;
        int i = c9252yR0.R;
        Object[] objArr = c9252yR0.Q;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = null;
        }
        c9252yR0.R = 0;
        c9252yR0.O = false;
        C7398rW2 c7398rW2 = (C7398rW2) this.c;
        C8266uk1 c8266uk1 = ((C0282Cs) c7398rW2.Q).a;
        int i4 = c8266uk1.Q;
        if (i4 > 0) {
            Object[] objArr2 = c8266uk1.O;
            do {
                ((C9350yn1) objArr2[i2]).f();
                i2++;
            } while (i2 < i4);
        }
        ((C0282Cs) c7398rW2.Q).a.h();
    }

    public void p(List list) {
        this.e = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                UR ur = (UR) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", ur.a);
                jSONObject.put("user_id", ur.b);
                jSONObject.put("device_id", ur.c);
                jSONObject.put("intimacy_level", ur.d);
                jSONObject.put("opted_in_at", ur.e);
                jSONObject.put("terms_version", ur.f);
                jSONObject.put("age_declared_18_plus", ur.g);
                jSONObject.put("payment_verified", ur.h);
                jSONObject.put("event", ur.i);
                jSONArray.put(jSONObject);
            }
            boolean z = this.a;
            boolean zIsEmpty = list.isEmpty();
            if (z && zIsEmpty) {
                return;
            }
            Bb3.o((File) this.c, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
