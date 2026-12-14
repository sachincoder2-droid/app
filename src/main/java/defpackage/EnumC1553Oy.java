package defpackage;

/* JADX INFO: renamed from: Oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1553Oy {
    PENDING_OPEN(false),
    OPENING(true),
    OPEN(true),
    CONFIGURED(true),
    CLOSING(true),
    CLOSED(false),
    RELEASING(true),
    RELEASED(false);

    public final boolean O;

    EnumC1553Oy(boolean z) {
        this.O = z;
    }
}
