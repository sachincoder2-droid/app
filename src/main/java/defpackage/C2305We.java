package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: We, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2305We implements InterfaceC2247Vp1, InterfaceC4405gK2 {
    public int O;
    public int P;
    public final Object Q;

    public C2305We(Context context) {
        this.P = 0;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC2247Vp1
    public int c(int i) {
        int iC = ((InterfaceC2247Vp1) this.Q).c(i);
        if (i >= 0 && i <= this.P) {
            OJ2.c(iC, this.O, i);
        }
        return iC;
    }

    @Override // defpackage.InterfaceC2247Vp1
    public int d(int i) {
        int iD = ((InterfaceC2247Vp1) this.Q).d(i);
        if (i >= 0 && i <= this.O) {
            OJ2.b(iD, this.P, i);
        }
        return iD;
    }

    public synchronized void e(List list) {
        if (list.isEmpty()) {
            return;
        }
        ((C8791wi) this.Q).h(list);
        while (true) {
            C8791wi c8791wi = (C8791wi) this.Q;
            if (c8791wi.Q <= this.O) {
                return;
            } else {
                c8791wi.o();
            }
        }
    }

    public byte[] f(int i) {
        if (i < 0) {
            return null;
        }
        int i2 = this.O;
        if (this.P - i2 < i) {
            return null;
        }
        byte[] bArrR = AbstractC0450Ei.r((byte[]) this.Q, i2, i2 + i);
        this.O += i;
        return bArrR;
    }

    public synchronized int g() {
        int i;
        try {
            C8791wi<List> c8791wi = (C8791wi) this.Q;
            i = 0;
            if (!(c8791wi instanceof Collection) || !c8791wi.isEmpty()) {
                for (List list : c8791wi) {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((P90) it.next()).b.a != EnumC2866ab0.R) {
                                i++;
                                if (i >= 0) {
                                    break;
                                }
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public synchronized List h() {
        Object next;
        int i;
        int i2;
        int i3;
        EnumC2866ab0 enumC2866ab0;
        try {
            C8791wi c8791wi = (C8791wi) this.Q;
            ArrayList<List> arrayList = new ArrayList();
            for (Object obj : c8791wi) {
                List list = (List) obj;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((P90) it.next()).b.a != EnumC2866ab0.R) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                List list2 = (List) ((C8791wi) this.Q).m();
                return list2 != null ? AbstractC6552oM.l0(list2, 1) : Q50.O;
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                for (P90 p90 : (List) it2.next()) {
                    C3134bb0 c3134bb0 = p90.b.b;
                    if (c3134bb0 != null) {
                        String str = c3134bb0.a;
                        Object arrayList3 = linkedHashMap.get(str);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            linkedHashMap.put(str, arrayList3);
                        }
                        ((List) arrayList3).add(p90);
                    }
                }
            }
            Iterator it3 = linkedHashMap.entrySet().iterator();
            int i4 = 0;
            while (it3.hasNext()) {
                List list3 = (List) ((Map.Entry) it3.next()).getValue();
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it4 = list3.iterator();
                    i2 = 0;
                    while (it4.hasNext()) {
                        if (((P90) it4.next()).b.a == EnumC2866ab0.O && (i2 = i2 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it5 = list3.iterator();
                    i3 = 0;
                    while (it5.hasNext()) {
                        EnumC2866ab0 enumC2866ab1 = ((P90) it5.next()).b.a;
                        if (enumC2866ab1 == EnumC2866ab0.O || enumC2866ab1 == EnumC2866ab0.P) {
                            i3++;
                            if (i3 < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                }
                Iterator it6 = list3.iterator();
                if (!it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object next2 = it6.next();
                if (it6.hasNext()) {
                    float f = ((P90) next2).b.c;
                    do {
                        Object next3 = it6.next();
                        float f2 = ((P90) next3).b.c;
                        if (Float.compare(f, f2) < 0) {
                            next2 = next3;
                            f = f2;
                        }
                    } while (it6.hasNext());
                }
                P90 p91 = (P90) next2;
                if (i2 * 2 > size) {
                    enumC2866ab0 = EnumC2866ab0.O;
                } else if (i3 * 2 > size) {
                    enumC2866ab0 = EnumC2866ab0.P;
                }
                arrayList2.add(new P90(p91.a, C3401cb0.a(p91.b, enumC2866ab0, 14)));
                i4++;
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            for (List list4 : arrayList) {
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it7 = list4.iterator();
                    i = 0;
                    while (it7.hasNext()) {
                        if (((P90) it7.next()).b.a != EnumC2866ab0.R && (i = i + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                arrayList4.add(Integer.valueOf(i));
            }
            List listJ0 = AbstractC6552oM.j0(arrayList4);
            int iIntValue = ((Number) listJ0.get(listJ0.size() / 2)).intValue() - i4;
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            Iterator it8 = ((Iterable) AbstractC6552oM.R(arrayList)).iterator();
            do {
                if (!it8.hasNext()) {
                    next = null;
                    break;
                }
                next = it8.next();
            } while (((P90) next).b.a != EnumC2866ab0.Q);
            P90 p92 = (P90) next;
            if (p92 == null) {
                p92 = (P90) AbstractC6552oM.I((List) AbstractC6552oM.R(arrayList));
            }
            for (int i5 = 0; i5 < iIntValue; i5++) {
                arrayList2.add(new P90(p92.a, new C3401cb0(EnumC2866ab0.Q, null, p92.b.c, 0.0f)));
            }
            return arrayList2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Integer i() {
        int i = this.O;
        if (this.P - i < 2) {
            return null;
        }
        byte[] bArr = (byte[]) this.Q;
        int i2 = (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
        this.O = i + 2;
        return Integer.valueOf(i2);
    }

    @Override // defpackage.InterfaceC4405gK2
    public int j() {
        return this.P;
    }

    public Integer k() {
        int i = this.O;
        if (this.P - i < 1) {
            return null;
        }
        this.O = i + 1;
        return Integer.valueOf(((byte[]) this.Q)[i] & 255);
    }

    public synchronized int l() {
        PackageInfo packageInfo;
        if (this.O == 0) {
            try {
                packageInfo = PW2.a((Context) this.Q).a.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e) {
                "Failed to find package ".concat(e.toString());
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.O = packageInfo.versionCode;
            }
        }
        return this.O;
    }

    public synchronized int m() {
        int i = this.P;
        if (i != 0) {
            return i;
        }
        Context context = (Context) this.Q;
        PackageManager packageManager = context.getPackageManager();
        if (PW2.a(context).a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
            this.P = 2;
            return 2;
        }
        this.P = 2;
        return 2;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((C6956pr2) this.Q).r(j, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    @Override // defpackage.InterfaceC4405gK2
    public int s() {
        return this.O;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((C6956pr2) this.Q).t(j, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    public C2305We(int i, int i2, int i3) {
        switch (i3) {
            case 3:
                this.Q = null;
                this.O = i;
                int i4 = i2 & 7;
                this.P = i4 == 0 ? 8 : i4;
                break;
            default:
                this.O = i;
                this.P = i2;
                this.Q = new C8791wi();
                break;
        }
    }

    public C2305We(InterfaceC2247Vp1 interfaceC2247Vp1, int i, int i2) {
        this.Q = interfaceC2247Vp1;
        this.O = i;
        this.P = i2;
    }

    public C2305We(int i) {
        switch (i) {
            case 3:
                this.Q = new C2305We[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                this.O = 0;
                this.P = 0;
                break;
            case 4:
                this.Q = new float[2];
                break;
            default:
                this.O = 3;
                this.P = 12;
                this.Q = new HashMap();
                break;
        }
    }

    public C2305We(int i, int i2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = i;
        this.P = i2;
        this.Q = interfaceC0035Ai0;
    }

    public C2305We(byte[] bArr, int i, int i2) {
        this.Q = bArr;
        int i3 = AbstractC9316yf3.i(i, 0, bArr.length);
        this.O = i3;
        this.P = AbstractC9316yf3.i(i2, i3, bArr.length);
    }

    public C2305We(int i, int i2, InterfaceC5939m40 interfaceC5939m40) {
        this.O = i;
        this.P = i2;
        this.Q = new C6956pr2(new C7968te0(i, i2, interfaceC5939m40));
    }
}
