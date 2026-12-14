package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5101ix implements PL1 {
    public final C5410k52 a;
    public List b = null;

    public C5101ix(C9124xy c9124xy) {
        this.a = c9124xy.b();
    }

    public final ArrayList c() {
        if (this.b == null) {
            Size[] sizeArrJ = this.a.j(34);
            List listAsList = sizeArrJ != null ? Arrays.asList((Size[]) sizeArrJ.clone()) : Collections.emptyList();
            this.b = listAsList;
            Objects.toString(listAsList);
        }
        return new ArrayList(this.b);
    }
}
