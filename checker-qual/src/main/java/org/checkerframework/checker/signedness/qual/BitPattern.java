package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * The value represents a bit pattern, not an arithmetic quantity. Bit patterns are used to
 * represent data structures or sets of flags, such as the return value of {@code
 * Double.doubleToLongBits}.
 *
 * <p>Bitwise operations (e.g., {@code &}, {@code |}, {@code ^}, {@code <<}, {@code >>}, {@code
 * >>>}, {@code ~}) are permitted on {@code @BitPattern} values. Arithmetic operations (e.g., {@code
 * +}, {@code -}, {@code *}, {@code /}, {@code %}, {@code ++}, {@code --}) and comparison operations
 * (e.g., {@code <}, {@code >}, {@code <=}, {@code >=}) are forbidden.
 *
 * <p>This type qualifier is a subtype of {@link UnknownSignedness} and a supertype of {@link
 * SignednessBottom}, but is unrelated to {@link Signed}, {@link Unsigned}, and other signedness
 * qualifiers.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 * @see <a href="https://github.com/typetools/checker-framework/issues/3221">Issue #3221</a>
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf({UnknownSignedness.class})
public @interface BitPattern {}
