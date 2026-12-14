package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: dD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3571dD {
    public final ArrayList a;

    public C3571dD(int i) {
        switch (i) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public void a(String str, String... strArr) {
        for (String str2 : strArr) {
            this.a.add(new C3838eD(str, str2));
        }
    }
}
