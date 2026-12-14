package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ju, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1018Ju {
    public int a;
    public boolean b;
    public Object c;

    public C1018Ju() {
        this.c = new Object[4];
        this.a = 0;
    }

    public String a() {
        String strQ = AbstractC6552oM.Q((List) this.c, "\n", null, null, null, 62);
        List list = (List) this.c;
        int size = list.size();
        int i = this.a;
        return AbstractC3708dj.j(strQ, i > size ? AbstractC1329Mu.g("\n(", i - list.size(), " aur elements nahi dikhaye — poori list ke liye read_screen_elements.)") : "");
    }

    public void b(Object obj) {
        obj.getClass();
        d(this.a + 1);
        Object[] objArr = (Object[]) this.c;
        int i = this.a;
        this.a = i + 1;
        objArr[i] = obj;
    }

    public void c(Collection collection) {
        if (collection instanceof Collection) {
            Collection collection2 = collection;
            d(collection2.size() + this.a);
            if (collection2 instanceof AbstractC6200n23) {
                this.a = ((AbstractC6200n23) collection2).d((Object[]) this.c, this.a);
                return;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public void d(int i) {
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        if (length >= i) {
            if (this.b) {
                this.c = (Object[]) objArr.clone();
                this.b = false;
                return;
            }
            return;
        }
        int i2 = length + (length >> 1) + 1;
        if (i2 < i) {
            int iHighestOneBit = Integer.highestOneBit(i - 1);
            i2 = iHighestOneBit + iHighestOneBit;
        }
        if (i2 < 0) {
            i2 = Reader.READ_DONE;
        }
        this.c = Arrays.copyOf(objArr, i2);
        this.b = false;
    }

    public C4063f33 e() {
        this.b = true;
        Object[] objArr = (Object[]) this.c;
        int i = this.a;
        C8075u23 c8075u23 = AbstractC9415z23.P;
        return i == 0 ? C4063f33.S : new C4063f33(objArr, i);
    }

    public C1018Ju(C3718dl1 c3718dl1, AbstractC7797t03 abstractC7797t03, int i, boolean z, int i2) {
        c3718dl1 = (i2 & 1) != 0 ? null : c3718dl1;
        i = (i2 & 4) != 0 ? 1 : i;
        z = (i2 & 8) != 0 ? false : z;
        this.c = c3718dl1;
        this.a = i;
        this.b = z;
    }
}
