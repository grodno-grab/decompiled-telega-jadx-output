package kotlin.reflect;

/* JADX INFO: compiled from: KClass.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface KClass extends KDeclarationContainer, KAnnotatedElement {
    String getQualifiedName();

    String getSimpleName();

    boolean isInstance(Object obj);
}
