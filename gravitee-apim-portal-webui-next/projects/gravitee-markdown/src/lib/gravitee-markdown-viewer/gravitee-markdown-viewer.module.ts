/*
 * Copyright (C) 2024 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
import { NgModule } from '@angular/core';
import { DynamicHooksComponent } from 'ngx-dynamic-hooks';

import { GraviteeMarkdownViewerComponent } from './gravitee-markdown-viewer.component';
import { GmdMdComponent } from '../components/block/gmd-md.component';
import { GmdButtonComponent } from '../components/button/gmd-button.component';
import { GmdCardModule } from '../components/card/gmd-card.module';
import { GmdCheckboxComponent } from '../components/checkbox/gmd-checkbox.component';
import { CellComponent } from '../components/grid/cell/cell.component';
import { GridComponent } from '../components/grid/grid.component';
import { GmdInputComponent } from '../components/input/gmd-input.component';
import { GmdRadioComponent } from '../components/radio/gmd-radio.component';
import { GmdSelectComponent } from '../components/select/gmd-select.component';
import { GmdTextareaComponent } from '../components/textarea/gmd-textarea.component';
import { GraviteeMarkdownRendererService } from '../services/gravitee-markdown-renderer.service';

@NgModule({
  imports: [
    DynamicHooksComponent,
    GmdInputComponent,
    GmdTextareaComponent,
    GmdSelectComponent,
    GmdCheckboxComponent,
    GmdRadioComponent,
    GmdButtonComponent,
    GmdCardModule,
    GmdMdComponent,
    GridComponent,
    CellComponent,
  ],
  providers: [GraviteeMarkdownRendererService],
  exports: [GraviteeMarkdownViewerComponent],
  declarations: [GraviteeMarkdownViewerComponent],
})
export class GraviteeMarkdownViewerModule {}
