package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: nD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6250nD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6518oD1 S;
    public final /* synthetic */ LinkedHashMap T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6250nD1(C6518oD1 c6518oD1, LinkedHashMap linkedHashMap, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6518oD1;
        this.T = linkedHashMap;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6250nD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6250nD1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Collection collection;
        int i;
        int i2;
        int i3;
        C7857tD1 c7857tD1;
        Gg3.i(obj);
        O90 o90 = Q90.m;
        C6518oD1 c6518oD1 = this.S;
        Q90 q90B = o90.b(c6518oD1.a);
        if (q90B == null) {
            return null;
        }
        C9561zb0 c9561zb0 = C9561zb0.a;
        ArrayList arrayListC = C9561zb0.c();
        LinkedHashMap linkedHashMap = this.T;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            C9036xd1 c9036xd1 = (C9036xd1) entry.getValue();
            Bitmap bitmapJ = C1799Rh1.j(c6518oD1.a, c9036xd1.b, 1280);
            if (bitmapJ == null) {
                collection = Q50.O;
            } else {
                try {
                    ArrayList arrayListB = Q90.b(q90B, bitmapJ, arrayListC);
                    bitmapJ.recycle();
                    collection = arrayListB;
                } catch (Throwable th) {
                    bitmapJ.recycle();
                    throw th;
                }
            }
            c6518oD1.b.k(collection);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collection) {
                if (((P90) obj2).b.a == EnumC2866ab0.O) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C3134bb0 c3134bb0 = ((P90) it.next()).b.b;
                if (c3134bb0 == null) {
                    c7857tD1 = null;
                } else {
                    C9561zb0 c9561zb1 = C9561zb0.a;
                    String str2 = c3134bb0.a;
                    C1404Nm2 c1404Nm2A = C9561zb0.a(str2);
                    String str3 = c1404Nm2A != null ? c1404Nm2A.g : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    c7857tD1 = new C7857tD1(str2, c3134bb0.b, str3, AbstractC2894ag3.b(c3134bb0.c, "boss"));
                }
                if (c7857tD1 != null) {
                    arrayList3.add(c7857tD1);
                }
                q90B = q90B;
            }
            Q90 q90 = q90B;
            int i4 = 0;
            if (collection.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = collection.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    if (((P90) it2.next()).b.a == EnumC2866ab0.P && (i5 = i5 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
                i = i5;
            }
            if (collection.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it3 = collection.iterator();
                int i6 = 0;
                while (it3.hasNext()) {
                    if (((P90) it3.next()).b.a == EnumC2866ab0.Q && (i6 = i6 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
                i2 = i6;
            }
            if (collection.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it4 = collection.iterator();
                while (it4.hasNext()) {
                    if (((P90) it4.next()).b.a == EnumC2866ab0.R && (i4 = i4 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
                i3 = i4;
            }
            arrayList.add(new C6786pD1(c9036xd1.a, str, arrayList3, i, i2, i3));
            q90B = q90;
        }
        return arrayList;
    }
}
