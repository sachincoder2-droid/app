package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: fd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4214fd0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ArrayList Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4214fd0(ArrayList arrayList, int i) {
        super(1);
        this.P = i;
        this.Q = arrayList;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.add((String) obj);
                return UG2.a;
            case 1:
                String str = (String) obj;
                ArrayList arrayList = this.Q;
                synchronized (arrayList) {
                    arrayList.add(str);
                }
                return UG2.a;
            case 2:
                String str2 = (String) obj;
                if (str2.length() != 0) {
                    int iK = AbstractC5868ln2.K(str2, '\t', 0, false, 6);
                    int i = iK + 1;
                    int iK2 = AbstractC5868ln2.K(str2, '\t', i, false, 4);
                    if (iK >= 0 && iK2 >= 0) {
                        this.Q.add(new C5911ly1(str2.substring(iK2 + 1), Double.valueOf(Double.parseDouble(str2.substring(i, iK2)))));
                    }
                }
                return UG2.a;
            default:
                C4420gO1 c4420gO1 = (C4420gO1) obj;
                ArrayList arrayList2 = this.Q;
                synchronized (arrayList2) {
                    arrayList2.add(c4420gO1);
                }
                return UG2.a;
        }
    }
}
