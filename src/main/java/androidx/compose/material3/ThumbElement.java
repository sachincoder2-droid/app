package androidx.compose.material3;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1703Qj1;
import defpackage.DB2;
import defpackage.PU0;
import defpackage.Ug3;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/ThumbElement;", "Lhi1;", "LDB2;", "material3_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class ThumbElement extends AbstractC4776hi1 {
    public final C1703Qj1 b;
    public final boolean c;

    public ThumbElement(C1703Qj1 c1703Qj1, boolean z) {
        this.b = c1703Qj1;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return AbstractC2894ag3.b(this.b, thumbElement.b) && this.c == thumbElement.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        DB2 db2 = new DB2();
        db2.b0 = this.b;
        db2.c0 = this.c;
        db2.g0 = Float.NaN;
        db2.h0 = Float.NaN;
        return db2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        DB2 db2 = (DB2) abstractC2902ai1;
        db2.b0 = this.b;
        boolean z = db2.c0;
        boolean z2 = this.c;
        if (z != z2) {
            Ug3.d(db2);
        }
        db2.c0 = z2;
        if (db2.f0 == null && !Float.isNaN(db2.h0)) {
            db2.f0 = PU0.a(db2.h0);
        }
        if (db2.e0 != null || Float.isNaN(db2.g0)) {
            return;
        }
        db2.e0 = PU0.a(db2.g0);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.b + ", checked=" + this.c + ')';
    }
}
