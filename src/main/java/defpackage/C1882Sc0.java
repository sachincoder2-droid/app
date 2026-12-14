package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: Sc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1882Sc0 extends AbstractC2706a0 {
    public final ArrayDeque Q;
    public final /* synthetic */ C2090Uc0 R;

    public C1882Sc0(C2090Uc0 c2090Uc0) {
        this.R = c2090Uc0;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.Q = arrayDeque;
        boolean zIsDirectory = c2090Uc0.a.isDirectory();
        File file = c2090Uc0.a;
        if (zIsDirectory) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new C1674Qc0(file));
        } else {
            this.O = 3;
        }
    }

    @Override // defpackage.AbstractC2706a0
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.Q;
            AbstractC1986Tc0 abstractC1986Tc0 = (AbstractC1986Tc0) arrayDeque.peek();
            if (abstractC1986Tc0 == null) {
                file = null;
                break;
            }
            File fileA = abstractC1986Tc0.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(abstractC1986Tc0.a) || !fileA.isDirectory() || arrayDeque.size() >= this.R.f) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.O = 3;
        } else {
            this.P = file;
            this.O = 1;
        }
    }

    public final AbstractC1466Oc0 b(File file) {
        int iC = AbstractC0094Ax.C(this.R.b);
        if (iC == 0) {
            return new C1778Rc0(this, file);
        }
        if (iC == 1) {
            return new C1570Pc0(this, file);
        }
        throw new C6288nN();
    }
}
