package defpackage;

/* JADX INFO: renamed from: Gk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0667Gk0 implements InterfaceC0752Hf1 {
    public static final C0667Gk0 b = new C0667Gk0(0);
    public final /* synthetic */ int a;

    public /* synthetic */ C0667Gk0(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC0752Hf1
    public final boolean isSupported(Class cls) {
        switch (this.a) {
            case 0:
                return AbstractC0979Jk0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // defpackage.InterfaceC0752Hf1
    public final TN1 messageInfoFor(Class cls) {
        switch (this.a) {
            case 0:
                if (!AbstractC0979Jk0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (TN1) AbstractC0979Jk0.g(cls.asSubclass(AbstractC0979Jk0.class)).f(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
