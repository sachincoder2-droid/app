package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class IN implements BN {
    public static final GN h = new GN(0);
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public IN(Account account, Set set, String str, String str2) {
        C9022xa2 c9022xa2 = C9022xa2.b;
        this.a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.b = setEmptySet;
        Map mapEmptyMap = Collections.emptyMap();
        this.d = str;
        this.e = str2;
        this.f = c9022xa2;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = mapEmptyMap.values().iterator();
        if (it.hasNext()) {
            AbstractC9355yo2.m(it.next());
            throw null;
        }
        this.c = Collections.unmodifiableSet(hashSet);
    }

    public void a(Map map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            C7092qN c7092qN = (C7092qN) entry.getKey();
            LM1 lm1 = (LM1) entry.getValue();
            int i = c7092qN.d;
            if (i == 1 || (i == 2 && z)) {
                lm1.get();
            }
        }
        B70 b70 = (B70) this.e;
        synchronized (b70) {
            arrayDeque = b70.b;
            if (arrayDeque != null) {
                b70.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                AbstractC9355yo2.m(it.next());
                throw null;
            }
        }
    }

    @Override // defpackage.BN
    public synchronized LM1 c(C3345cN1 c3345cN1) {
        EK0 ek0 = (EK0) ((HashMap) this.c).get(c3345cN1);
        if (ek0 != null) {
            return ek0;
        }
        return h;
    }

    public C0406Dx d(String str) throws C0102Az {
        if (!((ArrayList) this.f).contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        C0614Fx c0614FxI = i(str);
        C9608zl c9608zl = (C9608zl) this.c;
        Executor executor = c9608zl.a;
        return new C0406Dx((C5913lz) this.e, str, c0614FxI, (C0734Hb) this.b, (C8324uz) this.d, executor, c9608zl.b, (C6723p00) this.g);
    }

    @Override // defpackage.BN
    public synchronized LM1 g(C3345cN1 c3345cN1) {
        Ke3.a(c3345cN1, "Null interface requested.");
        return (LM1) ((HashMap) this.b).get(c3345cN1);
    }

    public C0614Fx i(String str) throws C0102Az {
        HashMap map = (HashMap) this.a;
        try {
            C0614Fx c0614Fx = (C0614Fx) map.get(str);
            if (c0614Fx != null) {
                return c0614Fx;
            }
            C0614Fx c0614Fx2 = new C0614Fx(str, (C5913lz) this.e);
            map.put(str, c0614Fx2);
            return c0614Fx2;
        } catch (C4571gy e) {
            throw new C0102Az(e);
        }
    }

    public void j(boolean z) {
        HashMap map;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean boolValueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, boolValueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            map = new HashMap((HashMap) this.a);
        }
        a(map, z);
    }

    public void k() {
        for (C7092qN c7092qN : ((HashMap) this.a).keySet()) {
            for (JY jy : c7092qN.c) {
                if (jy.b == 2 && !((HashMap) this.c).containsKey(jy.a)) {
                    HashMap map = (HashMap) this.c;
                    C3345cN1 c3345cN1 = jy.a;
                    Set setEmptySet = Collections.emptySet();
                    EK0 ek0 = new EK0();
                    ek0.b = null;
                    ek0.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    ek0.a.addAll(setEmptySet);
                    map.put(c3345cN1, ek0);
                } else if (((HashMap) this.b).containsKey(jy.a)) {
                    continue;
                } else {
                    int i = jy.b;
                    if (i == 1) {
                        throw new C0964Jg1("Unsatisfied dependency for component " + c7092qN + ": " + jy.a);
                    }
                    if (i != 2) {
                        HashMap map2 = (HashMap) this.b;
                        C3345cN1 c3345cN2 = jy.a;
                        C2485Xx c2485Xx = C6703ov1.c;
                        GN gn = C6703ov1.d;
                        C6703ov1 c6703ov1 = new C6703ov1();
                        c6703ov1.a = c2485Xx;
                        c6703ov1.b = gn;
                        map2.put(c3345cN2, c6703ov1);
                    }
                }
            }
        }
    }

    public ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7092qN c7092qN = (C7092qN) it.next();
            if (c7092qN.e == 0) {
                LM1 lm1 = (LM1) ((HashMap) this.a).get(c7092qN);
                for (C3345cN1 c3345cN1 : c7092qN.b) {
                    HashMap map = (HashMap) this.b;
                    if (map.containsKey(c3345cN1)) {
                        arrayList2.add(new M7(18, (C6703ov1) ((LM1) map.get(c3345cN1)), lm1));
                    } else {
                        map.put(c3345cN1, lm1);
                    }
                }
            }
        }
        return arrayList2;
    }

    public ArrayList m() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            C7092qN c7092qN = (C7092qN) entry.getKey();
            if (c7092qN.e != 0) {
                LM1 lm1 = (LM1) entry.getValue();
                for (C3345cN1 c3345cN1 : c7092qN.b) {
                    if (!map.containsKey(c3345cN1)) {
                        map.put(c3345cN1, new HashSet());
                    }
                    ((Set) map.get(c3345cN1)).add(lm1);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = (HashMap) this.c;
            if (map2.containsKey(key)) {
                EK0 ek0 = (EK0) map2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new M7(19, ek0, (LM1) it.next()));
                }
            } else {
                C3345cN1 c3345cN2 = (C3345cN1) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                EK0 ek1 = new EK0();
                ek1.b = null;
                ek1.a = Collections.newSetFromMap(new ConcurrentHashMap());
                ek1.a.addAll(set);
                map2.put(c3345cN2, ek1);
            }
        }
        return arrayList;
    }

    public IN(Context context, C9608zl c9608zl, C7520rz c7520rz) throws DA0 {
        String strA;
        this.a = new HashMap();
        this.c = c9608zl;
        C5913lz c5913lzA = C5913lz.a(context, c9608zl.b);
        this.e = c5913lzA;
        this.g = C6723p00.b(context);
        try {
            ArrayList<String> arrayList = new ArrayList();
            YJ1 yj1 = c5913lzA.a;
            yj1.getClass();
            try {
                List<String> listAsList = Arrays.asList(((CameraManager) yj1.P).getCameraIdList());
                if (c7520rz == null) {
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                } else {
                    try {
                        strA = Zf3.a(c5913lzA, c7520rz.c(), listAsList);
                    } catch (IllegalStateException unused) {
                        strA = null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : listAsList) {
                        if (!str.equals(strA)) {
                            arrayList2.add(i(str));
                        }
                    }
                    Iterator it2 = c7520rz.a(arrayList2).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((InterfaceC1449Ny) it2.next()).e());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList) {
                    if (!str2.equals("0") && !str2.equals("1")) {
                        if (!"robolectric".equals(Build.FINGERPRINT)) {
                            try {
                                int[] iArr = (int[]) ((C5913lz) this.e).b(str2).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                                if (iArr != null) {
                                    for (int i : iArr) {
                                        if (i != 0) {
                                        }
                                    }
                                }
                            } catch (C4571gy e) {
                                throw new DA0(new C0102Az(e));
                            }
                        }
                        arrayList3.add(str2);
                        break;
                    } else {
                        arrayList3.add(str2);
                    }
                }
                this.f = arrayList3;
                C5913lz c5913lz = (C5913lz) this.e;
                C0734Hb c0734Hb = new C0734Hb();
                c0734Hb.a = 0;
                c0734Hb.c = new HashMap();
                c0734Hb.e = new HashSet();
                c0734Hb.b = new ArrayList();
                c0734Hb.d = new ArrayList();
                try {
                    c0734Hb.e = c5913lz.a.k();
                } catch (C4571gy unused2) {
                }
                Iterator it3 = ((Set) c0734Hb.e).iterator();
                while (it3.hasNext()) {
                    ArrayList arrayList4 = new ArrayList((Set) it3.next());
                    if (arrayList4.size() >= 2) {
                        String str3 = (String) arrayList4.get(0);
                        String str4 = (String) arrayList4.get(1);
                        HashMap map = (HashMap) c0734Hb.c;
                        if (!map.containsKey(str3)) {
                            map.put(str3, new ArrayList());
                        }
                        if (!map.containsKey(str4)) {
                            map.put(str4, new ArrayList());
                        }
                        ((List) map.get(str3)).add((String) arrayList4.get(1));
                        ((List) map.get(str4)).add((String) arrayList4.get(0));
                    }
                }
                this.b = c0734Hb;
                C8324uz c8324uz = new C8324uz(c0734Hb);
                this.d = c8324uz;
                ((ArrayList) c0734Hb.b).add(c8324uz);
            } catch (CameraAccessException e2) {
                throw new C4571gy(e2);
            }
        } catch (C0102Az e3) {
            throw new DA0(e3);
        } catch (C4571gy e4) {
            throw new DA0(new C0102Az(e4));
        }
    }

    public IN(Executor executor, ArrayList arrayList, ArrayList arrayList2, FN fn) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        B70 b70 = new B70(executor);
        this.e = b70;
        this.g = fn;
        ArrayList<C7092qN> arrayList3 = new ArrayList();
        arrayList3.add(C7092qN.c(b70, B70.class, InterfaceC6408no2.class, QM1.class));
        arrayList3.add(C7092qN.c(this, IN.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C7092qN c7092qN = (C7092qN) it.next();
            if (c7092qN != null) {
                arrayList3.add(c7092qN);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((LM1) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((FN) this.g).c(componentRegistrar));
                        it3.remove();
                    }
                } catch (C9464zD0 unused) {
                    it3.remove();
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((C7092qN) it4.next()).b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (((HashSet) this.d).contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        ((HashSet) this.d).add(obj.toString());
                    }
                }
            }
            if (((HashMap) this.a).isEmpty()) {
                A03.l(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                A03.l(arrayList6);
            }
            for (C7092qN c7092qN2 : arrayList3) {
                ((HashMap) this.a).put(c7092qN2, new C3061bJ0(new HN(0, this, c7092qN2)));
            }
            arrayList5.addAll(l(arrayList3));
            arrayList5.addAll(m());
            k();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            a((HashMap) this.a, bool.booleanValue());
        }
    }
}
