package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: sH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7606sH2 implements InterfaceC0720Gx1 {
    public final C3816e8 a;
    public final String b;
    public final byte[] c;
    public final ArrayList d;
    public final LinkedHashMap e;
    public volatile boolean f;
    public final ConcurrentHashMap.KeySetView g;
    public final String h;

    public C7606sH2(byte[] bArr, C3816e8 c3816e8, String str, Map map, List list) {
        this.a = c3816e8;
        this.b = str;
        this.c = Arrays.copyOf(bArr, bArr.length);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            arrayList.add(Arrays.copyOf(bArr2, bArr2.length));
        }
        this.d = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(PU0.f(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            byte[] bArr3 = (byte[]) entry.getValue();
            linkedHashMap.put(key, Arrays.copyOf(bArr3, bArr3.length));
        }
        this.e = linkedHashMap;
        this.g = ConcurrentHashMap.newKeySet();
        byte[] bArr4 = AbstractC8404vG0.a;
        byte[] bArr5 = this.c;
        this.h = bArr5.length == 32 ? AbstractC0450Ei.D(AbstractC8404vG0.a(bArr5, AbstractC8404vG0.a, AbstractC8404vG0.c, 4), "", null, null, C0283Cs0.o0, 30) : "";
    }

    @Override // defpackage.InterfaceC0720Gx1
    public final EnumC0616Fx1 a(String str) {
        return b(str) != null ? EnumC0616Fx1.O : EnumC0616Fx1.P;
    }

    @Override // defpackage.InterfaceC0720Gx1
    public final byte[] b(String str) {
        byte[] bArr;
        if (this.f || (bArr = (byte[]) this.e.get(str)) == null) {
            return null;
        }
        if (!(!this.g.contains(str))) {
            bArr = null;
        }
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final void c(List list) {
        for (Map.Entry entry : this.e.entrySet()) {
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (!list.contains(str)) {
                this.g.add(str);
                AbstractC0450Ei.t(bArr);
            }
        }
    }

    public final List d() {
        if (this.f) {
            return Q50.O;
        }
        Set setKeySet = this.e.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!this.g.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.j0(arrayList);
    }

    public final List e() {
        if (this.f) {
            return Q50.O;
        }
        ArrayList<byte[]> arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (byte[] bArr : arrayList) {
            arrayList2.add(Arrays.copyOf(bArr, bArr.length));
        }
        return arrayList2;
    }

    public final void f() {
        this.f = true;
        AbstractC0450Ei.t(this.c);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            AbstractC0450Ei.t((byte[]) it.next());
        }
        Iterator it2 = this.e.values().iterator();
        while (it2.hasNext()) {
            AbstractC0450Ei.t((byte[]) it2.next());
        }
    }

    public final String toString() {
        return "UnlockGrant(kid=" + this.h + ", " + this.a + ", tier=" + this.b + ", packs=" + this.e.size() + ")";
    }
}
