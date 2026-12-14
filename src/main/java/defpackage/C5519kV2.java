package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: renamed from: kV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5519kV2 extends C5251jV2 {
    public C5519kV2(C7127qV2 c7127qV2, WindowInsets windowInsets) {
        super(c7127qV2, windowInsets);
    }

    @Override // defpackage.C6591oV2
    public C7127qV2 a() {
        return C7127qV2.c(null, this.c.consumeDisplayCutout());
    }

    @Override // defpackage.C6591oV2
    public C6455o00 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C6455o00(displayCutout);
    }

    @Override // defpackage.AbstractC4985iV2, defpackage.C6591oV2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5519kV2)) {
            return false;
        }
        C5519kV2 c5519kV2 = (C5519kV2) obj;
        return Objects.equals(this.c, c5519kV2.c) && Objects.equals(this.g, c5519kV2.g);
    }

    @Override // defpackage.C6591oV2
    public int hashCode() {
        return this.c.hashCode();
    }
}
