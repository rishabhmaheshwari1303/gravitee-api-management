# Checkbox Component

Single checkbox input with label, validation, and error display. It is designed for GMD forms and can emit field state when `fieldKey` is provided.

## Usage

### Basic

```html
<gmd-checkbox name="terms" label="Accept terms"></gmd-checkbox>
```

### Required

```html
<gmd-checkbox name="terms" label="Accept terms" required="true"></gmd-checkbox>
```

### Field key for form state

```html
<gmd-checkbox name="terms" label="Accept terms" fieldKey="terms" required="true"></gmd-checkbox>
```

## Properties

| Property | Type | Default | Description |
| --- | --- | --- | --- |
| `fieldKey` | `string \| undefined` | `undefined` | Key used to emit form state events. |
| `name` | `string` | `''` | Checkbox name and id. |
| `label` | `string \| undefined` | `undefined` | Label shown next to the checkbox. |
| `value` | `string \| undefined` | `undefined` | Initial value (`"true"` or `"false"`). |
| `required` | `boolean` | `false` | Marks the field as required. |
| `disabled` | `boolean` | `false` | Disables the checkbox. |

## Theming tokens

| Token | CSS Variable | Default |
| --- | --- | --- |
| `label-text-size` | `--gmd-checkbox-label-text-size` | `0.875rem` |
| `label-text-weight` | `--gmd-checkbox-label-text-weight` | `500` |
| `label-text-color` | `--gmd-checkbox-label-text-color` | `inherit` |
| `required-text-color` | `--gmd-checkbox-required-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-color` | `--gmd-checkbox-error-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-size` | `--gmd-checkbox-error-text-size` | `0.8125rem` |

### SCSS override example

```scss
@use '@gravitee/gravitee-markdown' as gmd;

.my-scope {
  @include gmd.checkbox-overrides((
    label-text-color: #111827,
    required-text-color: #dc2626,
  ));
}
```
