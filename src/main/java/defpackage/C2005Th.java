package defpackage;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: Th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2005Th implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ C2005Th(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = this.b;
        switch (this.a) {
            case 0:
                Map map = AbstractC2213Vh.a;
                return B52.c((Comparable) AbstractC2213Vh.b((C0854If) obj2, str).O, (Comparable) AbstractC2213Vh.b((C0854If) obj, str).O);
            default:
                String name = ((C9368ys) obj2).getName();
                Locale locale = Locale.ROOT;
                return B52.c(Boolean.valueOf(AbstractC2894ag3.b(name, str.toLowerCase(locale))), Boolean.valueOf(AbstractC2894ag3.b(((C9368ys) obj).getName(), str.toLowerCase(locale))));
        }
    }
}
