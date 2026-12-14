package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NK2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NK2(int i, List list) {
        super(1);
        this.P = i;
        this.Q = list;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 1:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 2:
                return "macro-" + ((C2837aU0) this.Q.get(((Number) obj).intValue())).a;
            case 3:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 4:
                return "mem-" + ((C3952ee1) this.Q.get(((Number) obj).intValue())).a;
            case 5:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 6:
                return "hid-" + ((C3952ee1) this.Q.get(((Number) obj).intValue())).a;
            case 7:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 8:
                return "card-" + ((CL1) this.Q.get(((Number) obj).intValue())).a;
            case 9:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 10:
                return AbstractC6079mb1.d(((JJ2) ((C5911ly1) this.Q.get(((Number) obj).intValue())).O).a, "doc-");
            default:
                this.Q.get(((Number) obj).intValue());
                return null;
        }
    }
}
