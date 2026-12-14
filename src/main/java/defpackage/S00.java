package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class S00 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ File Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S00(File file, int i) {
        super(1);
        this.P = i;
        this.Q = file;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(new File(this.Q, (String) obj).exists());
            case 1:
                String str = (String) obj;
                File file = this.Q;
                return Boolean.valueOf(new File(file, str).exists() || T00.b.contains(new File(file, str).getAbsolutePath()));
            default:
                return Boolean.valueOf(new File(this.Q, (String) obj).exists());
        }
    }
}
