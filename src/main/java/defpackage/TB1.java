package defpackage;

import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class TB1 {
    public CharSequence a;
    public IconCompat b;
    public String c;
    public String d;
    public boolean e;
    public boolean f;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TB1)) {
            return false;
        }
        TB1 tb1 = (TB1) obj;
        String str = this.d;
        String str2 = tb1.d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.a), Objects.toString(tb1.a)) && Objects.equals(this.c, tb1.c) && Boolean.valueOf(this.e).equals(Boolean.valueOf(tb1.e)) && Boolean.valueOf(this.f).equals(Boolean.valueOf(tb1.f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.a, this.c, Boolean.valueOf(this.e), Boolean.valueOf(this.f));
    }
}
